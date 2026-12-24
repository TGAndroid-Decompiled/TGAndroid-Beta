package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_editCloseFriends;
import org.telegram.tlgen.TLMethod_contacts_setBlocked;
public final class ktb implements View.OnClickListener {
    public final byte a;
    public final rtb b;

    public ktb(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override
    public final void onClick(View view) {
        utb utbVar;
        byte b = this.a;
        rtb rtbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = rtbVar.d;
                mv6 mv6Var = rtbVar.b;
                ArrayList arrayList = rtbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mv6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        mv6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                rtbVar.d0.C1.clear();
                rtbVar.y.d.a();
                rtbVar.g(true);
                rtbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = rtbVar.d;
                ArrayList arrayList3 = rtbVar.c;
                wtb wtbVar = rtbVar.d0;
                f81 f81Var = rtbVar.w;
                if (!f81Var.U) {
                    int i3 = wtb.W1;
                    int i4 = wtbVar.a;
                    HashMap hashMap3 = wtbVar.n1;
                    ArrayList arrayList4 = wtbVar.m1;
                    HashMap hashMap4 = wtbVar.r1;
                    ArrayList arrayList5 = wtbVar.q1;
                    pq7 v1 = pq7.v1(i4);
                    int i5 = rtbVar.a;
                    if (i5 == 5) {
                        jtb jtbVar = wtbVar.O1;
                        if (jtbVar != null) {
                            jtbVar.a(arrayList3);
                        }
                        wtbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLMethod_contacts_editCloseFriends tLMethod_contacts_editCloseFriends = new TLMethod_contacts_editCloseFriends();
                        tLMethod_contacts_editCloseFriends.id.addAll(arrayList3);
                        f81Var.setLoading(true);
                        ConnectionsManager.getInstance(wtbVar.a).sendRequest(tLMethod_contacts_editCloseFriends, new f4b(rtbVar, v1, (byte) 15));
                        return;
                    } else if (i5 == 0) {
                        int i6 = wtbVar.G1;
                        if (i6 == 3) {
                            utbVar = new utb(wtbVar.G1, wtbVar.a, new ArrayList(wtb.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = utbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = utbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            utbVar = new utb(i6, wtbVar.a, wtbVar.p1);
                        } else if (i6 == 4) {
                            utbVar = new utb(wtbVar.G1, wtbVar.a, new ArrayList(wtb.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = utbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = utbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            utbVar = new utb(i6, wtbVar.a, (ArrayList) null);
                        }
                        wtbVar.C0(utbVar, new xm8(wtbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (wtbVar.S1) {
                            wtbVar.B0();
                            wtbVar.C0(new utb(2, wtbVar.a, arrayList3), new xm8(wtbVar, (byte) 1), false);
                            return;
                        }
                        wtbVar.B0();
                        wtbVar.k1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (wtbVar.S1) {
                            HashSet I0 = wtb.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                wtbVar.B0();
                                utb utbVar2 = new utb(3, wtbVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = utbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = utbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                wtbVar.C0(utbVar2, new itb(rtbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!wtb.I0(arrayList3, hashMap2).isEmpty()) {
                            wtbVar.G1 = 3;
                            wtbVar.B0();
                            wtbVar.k1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = wtb.I0(arrayList3, hashMap2);
                        f81Var.setLoading(true);
                        upb R1 = pq7.v1(wtbVar.a).R1();
                        itb itbVar = new itb(rtbVar, (byte) 2);
                        int i7 = R1.a;
                        TLMethod_contacts_setBlocked tLMethod_contacts_setBlocked = new TLMethod_contacts_setBlocked();
                        tLMethod_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = R1.L;
                        tLMethod_contacts_setBlocked.limit = hashSet.size();
                        int size3 = R1.N - hashSet.size();
                        R1.N = size3;
                        if (size3 < 0) {
                            R1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = I02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer m1 = pq7.v1(i7).m1(l.longValue());
                            if (!(m1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tLMethod_contacts_setBlocked.id.add(m1);
                            }
                        }
                        R1.N = hashSet.size() + R1.N;
                        tLMethod_contacts_setBlocked.limit = Math.max(tLMethod_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod_contacts_setBlocked, new aka(itbVar, (byte) 8));
                        return;
                    } else {
                        wtbVar.G1 = i5;
                        wtbVar.B0();
                        wtbVar.k1.E(0);
                        return;
                    }
                }
                return;
            default:
                wtb wtbVar2 = rtbVar.d0;
                if (wtbVar2.H1) {
                    wtbVar2.F1 = 5;
                    wtbVar2.k1.E(1);
                    return;
                }
                wtb wtbVar3 = new wtb(rtbVar.getContext(), wtbVar2.K0);
                wtbVar3.O1 = new jtb(rtbVar, (byte) 1);
                wtbVar3.J1 = wtbVar2.J1;
                wtbVar3.show();
                return;
        }
    }
}
