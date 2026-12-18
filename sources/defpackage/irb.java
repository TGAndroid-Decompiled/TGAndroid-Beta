package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class irb implements View.OnClickListener {
    public final byte a;
    public final prb b;

    public irb(prb prbVar, byte b) {
        this.a = b;
        this.b = prbVar;
    }

    @Override
    public final void onClick(View view) {
        srb srbVar;
        byte b = this.a;
        prb prbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = prbVar.d;
                cu6 cu6Var = prbVar.b;
                ArrayList arrayList = prbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cu6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        cu6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                prbVar.d0.C1.clear();
                prbVar.y.d.a();
                prbVar.g(true);
                prbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = prbVar.d;
                ArrayList arrayList3 = prbVar.c;
                urb urbVar = prbVar.d0;
                f71 f71Var = prbVar.w;
                if (!f71Var.U) {
                    int i3 = urb.W1;
                    int i4 = urbVar.a;
                    HashMap hashMap3 = urbVar.n1;
                    ArrayList arrayList4 = urbVar.m1;
                    HashMap hashMap4 = urbVar.r1;
                    ArrayList arrayList5 = urbVar.q1;
                    ep7 s1 = ep7.s1(i4);
                    int i5 = prbVar.a;
                    if (i5 == 5) {
                        hrb hrbVar = urbVar.O1;
                        if (hrbVar != null) {
                            hrbVar.a(arrayList3);
                        }
                        urbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        f71Var.setLoading(true);
                        ConnectionsManager.getInstance(urbVar.a).sendRequest(tL_editCloseFriends, new x9b(prbVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = urbVar.G1;
                        if (i6 == 3) {
                            srbVar = new srb(urbVar.G1, urbVar.a, new ArrayList(urb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = srbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = srbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            srbVar = new srb(i6, urbVar.a, urbVar.p1);
                        } else if (i6 == 4) {
                            srbVar = new srb(urbVar.G1, urbVar.a, new ArrayList(urb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = srbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = srbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            srbVar = new srb(i6, urbVar.a, (ArrayList) null);
                        }
                        urbVar.B0(srbVar, new ll8(urbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (urbVar.S1) {
                            urbVar.A0();
                            urbVar.B0(new srb(2, urbVar.a, arrayList3), new ll8(urbVar, (byte) 1), false);
                            return;
                        }
                        urbVar.A0();
                        urbVar.k1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (urbVar.S1) {
                            HashSet H0 = urb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                urbVar.A0();
                                srb srbVar2 = new srb(3, urbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = srbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = srbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                urbVar.B0(srbVar2, new frb(prbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!urb.H0(arrayList3, hashMap2).isEmpty()) {
                            urbVar.G1 = 3;
                            urbVar.A0();
                            urbVar.k1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = urb.H0(arrayList3, hashMap2);
                        f71Var.setLoading(true);
                        vnb O1 = ep7.s1(urbVar.a).O1();
                        frb frbVar = new frb(prbVar, (byte) 2);
                        int i7 = O1.a;
                        TLRPC.TL_contacts_setBlocked tL_contacts_setBlocked = new TLRPC.TL_contacts_setBlocked();
                        tL_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = O1.L;
                        tL_contacts_setBlocked.limit = hashSet.size();
                        int size3 = O1.N - hashSet.size();
                        O1.N = size3;
                        if (size3 < 0) {
                            O1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = H02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer j1 = ep7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new u2a(frbVar, (byte) 10));
                        return;
                    } else {
                        urbVar.G1 = i5;
                        urbVar.A0();
                        urbVar.k1.E(0);
                        return;
                    }
                }
                return;
            default:
                urb urbVar2 = prbVar.d0;
                if (urbVar2.H1) {
                    urbVar2.F1 = 5;
                    urbVar2.k1.E(1);
                    return;
                }
                urb urbVar3 = new urb(prbVar.getContext(), urbVar2.K0);
                urbVar3.O1 = new hrb(prbVar, (byte) 1);
                urbVar3.J1 = urbVar2.J1;
                urbVar3.show();
                return;
        }
    }
}
