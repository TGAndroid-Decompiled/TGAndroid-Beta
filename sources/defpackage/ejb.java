package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ejb implements View.OnClickListener {
    public final byte a;
    public final ljb b;

    public ejb(ljb ljbVar, byte b) {
        this.a = b;
        this.b = ljbVar;
    }

    @Override
    public final void onClick(View view) {
        pjb pjbVar;
        byte b = this.a;
        ljb ljbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = ljbVar.d;
                ro6 ro6Var = ljbVar.b;
                ArrayList arrayList = ljbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ro6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ro6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                ljbVar.a0.z1.clear();
                ljbVar.y.d.a();
                ljbVar.g(true);
                ljbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = ljbVar.d;
                ArrayList arrayList3 = ljbVar.c;
                rjb rjbVar = ljbVar.a0;
                o61 o61Var = ljbVar.w;
                if (!o61Var.R) {
                    int i3 = rjb.T1;
                    int i4 = rjbVar.a;
                    HashMap hashMap3 = rjbVar.k1;
                    ArrayList arrayList4 = rjbVar.j1;
                    HashMap hashMap4 = rjbVar.o1;
                    ArrayList arrayList5 = rjbVar.n1;
                    ij7 s1 = ij7.s1(i4);
                    int i5 = ljbVar.a;
                    if (i5 == 5) {
                        djb djbVar = rjbVar.L1;
                        if (djbVar != null) {
                            djbVar.a(arrayList3);
                        }
                        rjbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        o61Var.setLoading(true);
                        ConnectionsManager.getInstance(rjbVar.a).sendRequest(tL_editCloseFriends, new q2b(ljbVar, s1, (byte) 10));
                        return;
                    } else if (i5 == 0) {
                        int i6 = rjbVar.D1;
                        if (i6 == 3) {
                            pjbVar = new pjb(rjbVar.D1, rjbVar.a, new ArrayList(rjb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = pjbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = pjbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            pjbVar = new pjb(i6, rjbVar.a, rjbVar.m1);
                        } else if (i6 == 4) {
                            pjbVar = new pjb(rjbVar.D1, rjbVar.a, new ArrayList(rjb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = pjbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = pjbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            pjbVar = new pjb(i6, rjbVar.a, (ArrayList) null);
                        }
                        rjbVar.B0(pjbVar, new pe8(rjbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (rjbVar.P1) {
                            rjbVar.A0();
                            rjbVar.B0(new pjb(2, rjbVar.a, arrayList3), new pe8(rjbVar, (byte) 1), false);
                            return;
                        }
                        rjbVar.A0();
                        rjbVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (rjbVar.P1) {
                            HashSet H0 = rjb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                rjbVar.A0();
                                pjb pjbVar2 = new pjb(3, rjbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = pjbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = pjbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                rjbVar.B0(pjbVar2, new cjb(ljbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!rjb.H0(arrayList3, hashMap2).isEmpty()) {
                            rjbVar.D1 = 3;
                            rjbVar.A0();
                            rjbVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = rjb.H0(arrayList3, hashMap2);
                        o61Var.setLoading(true);
                        yfb O1 = ij7.s1(rjbVar.a).O1();
                        cjb cjbVar = new cjb(ljbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = ij7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new rv9(cjbVar, (byte) 10));
                        return;
                    } else {
                        rjbVar.D1 = i5;
                        rjbVar.A0();
                        rjbVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                rjb rjbVar2 = ljbVar.a0;
                if (rjbVar2.E1) {
                    rjbVar2.C1 = 5;
                    rjbVar2.h1.E(1);
                    return;
                }
                rjb rjbVar3 = new rjb(ljbVar.getContext(), rjbVar2.H0);
                rjbVar3.L1 = new djb(ljbVar, (byte) 1);
                rjbVar3.G1 = rjbVar2.G1;
                rjbVar3.show();
                return;
        }
    }
}
