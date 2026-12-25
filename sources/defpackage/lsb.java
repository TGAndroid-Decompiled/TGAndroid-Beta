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
public final class lsb implements View.OnClickListener {
    public final byte a;
    public final ssb b;

    public lsb(ssb ssbVar, byte b) {
        this.a = b;
        this.b = ssbVar;
    }

    @Override
    public final void onClick(View view) {
        wsb wsbVar;
        byte b = this.a;
        ssb ssbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = ssbVar.d;
                jv6 jv6Var = ssbVar.b;
                ArrayList arrayList = ssbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jv6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        jv6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                ssbVar.d0.C1.clear();
                ssbVar.y.d.a();
                ssbVar.g(true);
                ssbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = ssbVar.d;
                ArrayList arrayList3 = ssbVar.c;
                ysb ysbVar = ssbVar.d0;
                d81 d81Var = ssbVar.w;
                if (!d81Var.U) {
                    int i3 = ysb.W1;
                    int i4 = ysbVar.a;
                    HashMap hashMap3 = ysbVar.n1;
                    ArrayList arrayList4 = ysbVar.m1;
                    HashMap hashMap4 = ysbVar.r1;
                    ArrayList arrayList5 = ysbVar.q1;
                    cq7 w1 = cq7.w1(i4);
                    int i5 = ssbVar.a;
                    if (i5 == 5) {
                        ksb ksbVar = ysbVar.O1;
                        if (ksbVar != null) {
                            ksbVar.a(arrayList3);
                        }
                        ysbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLMethod_contacts_editCloseFriends tLMethod_contacts_editCloseFriends = new TLMethod_contacts_editCloseFriends();
                        tLMethod_contacts_editCloseFriends.id.addAll(arrayList3);
                        d81Var.setLoading(true);
                        ConnectionsManager.getInstance(ysbVar.a).sendRequest(tLMethod_contacts_editCloseFriends, new g3b(ssbVar, w1, (byte) 14));
                        return;
                    } else if (i5 == 0) {
                        int i6 = ysbVar.G1;
                        if (i6 == 3) {
                            wsbVar = new wsb(ysbVar.G1, ysbVar.a, new ArrayList(ysb.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = wsbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = wsbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            wsbVar = new wsb(i6, ysbVar.a, ysbVar.p1);
                        } else if (i6 == 4) {
                            wsbVar = new wsb(ysbVar.G1, ysbVar.a, new ArrayList(ysb.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = wsbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = wsbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            wsbVar = new wsb(i6, ysbVar.a, (ArrayList) null);
                        }
                        ysbVar.C0(wsbVar, new xl8(ysbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (ysbVar.S1) {
                            ysbVar.B0();
                            ysbVar.C0(new wsb(2, ysbVar.a, arrayList3), new xl8(ysbVar, (byte) 1), false);
                            return;
                        }
                        ysbVar.B0();
                        ysbVar.k1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (ysbVar.S1) {
                            HashSet I0 = ysb.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                ysbVar.B0();
                                wsb wsbVar2 = new wsb(3, ysbVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = wsbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = wsbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                ysbVar.C0(wsbVar2, new jsb(ssbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!ysb.I0(arrayList3, hashMap2).isEmpty()) {
                            ysbVar.G1 = 3;
                            ysbVar.B0();
                            ysbVar.k1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = ysb.I0(arrayList3, hashMap2);
                        d81Var.setLoading(true);
                        uob S1 = cq7.w1(ysbVar.a).S1();
                        jsb jsbVar = new jsb(ssbVar, (byte) 2);
                        int i7 = S1.a;
                        TLMethod_contacts_setBlocked tLMethod_contacts_setBlocked = new TLMethod_contacts_setBlocked();
                        tLMethod_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = S1.L;
                        tLMethod_contacts_setBlocked.limit = hashSet.size();
                        int size3 = S1.N - hashSet.size();
                        S1.N = size3;
                        if (size3 < 0) {
                            S1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = I02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer n1 = cq7.w1(i7).n1(l.longValue());
                            if (!(n1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tLMethod_contacts_setBlocked.id.add(n1);
                            }
                        }
                        S1.N = hashSet.size() + S1.N;
                        tLMethod_contacts_setBlocked.limit = Math.max(tLMethod_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod_contacts_setBlocked, new aja(jsbVar, (byte) 8));
                        return;
                    } else {
                        ysbVar.G1 = i5;
                        ysbVar.B0();
                        ysbVar.k1.E(0);
                        return;
                    }
                }
                return;
            default:
                ysb ysbVar2 = ssbVar.d0;
                if (ysbVar2.H1) {
                    ysbVar2.F1 = 5;
                    ysbVar2.k1.E(1);
                    return;
                }
                ysb ysbVar3 = new ysb(ssbVar.getContext(), ysbVar2.K0);
                ysbVar3.O1 = new ksb(ssbVar, (byte) 1);
                ysbVar3.J1 = ysbVar2.J1;
                ysbVar3.show();
                return;
        }
    }
}
