package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class qjb implements View.OnClickListener {
    public final byte a;
    public final xjb b;

    public qjb(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void onClick(View view) {
        bkb bkbVar;
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = xjbVar.d;
                wo6 wo6Var = xjbVar.b;
                ArrayList arrayList = xjbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    wo6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        wo6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                xjbVar.a0.z1.clear();
                xjbVar.y.d.a();
                xjbVar.g(true);
                xjbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = xjbVar.d;
                ArrayList arrayList3 = xjbVar.c;
                dkb dkbVar = xjbVar.a0;
                o61 o61Var = xjbVar.w;
                if (!o61Var.R) {
                    int i3 = dkb.T1;
                    int i4 = dkbVar.a;
                    HashMap hashMap3 = dkbVar.k1;
                    ArrayList arrayList4 = dkbVar.j1;
                    HashMap hashMap4 = dkbVar.o1;
                    ArrayList arrayList5 = dkbVar.n1;
                    oj7 s1 = oj7.s1(i4);
                    int i5 = xjbVar.a;
                    if (i5 == 5) {
                        pjb pjbVar = dkbVar.L1;
                        if (pjbVar != null) {
                            pjbVar.a(arrayList3);
                        }
                        dkbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        o61Var.setLoading(true);
                        ConnectionsManager.getInstance(dkbVar.a).sendRequest(tL_editCloseFriends, new w2b(xjbVar, s1, (byte) 10));
                        return;
                    } else if (i5 == 0) {
                        int i6 = dkbVar.D1;
                        if (i6 == 3) {
                            bkbVar = new bkb(dkbVar.D1, dkbVar.a, new ArrayList(dkb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = bkbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = bkbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            bkbVar = new bkb(i6, dkbVar.a, dkbVar.m1);
                        } else if (i6 == 4) {
                            bkbVar = new bkb(dkbVar.D1, dkbVar.a, new ArrayList(dkb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = bkbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = bkbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            bkbVar = new bkb(i6, dkbVar.a, (ArrayList) null);
                        }
                        dkbVar.B0(bkbVar, new ve8(dkbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (dkbVar.P1) {
                            dkbVar.A0();
                            dkbVar.B0(new bkb(2, dkbVar.a, arrayList3), new ve8(dkbVar, (byte) 1), false);
                            return;
                        }
                        dkbVar.A0();
                        dkbVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (dkbVar.P1) {
                            HashSet H0 = dkb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                dkbVar.A0();
                                bkb bkbVar2 = new bkb(3, dkbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = bkbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = bkbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                dkbVar.B0(bkbVar2, new ojb(xjbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!dkb.H0(arrayList3, hashMap2).isEmpty()) {
                            dkbVar.D1 = 3;
                            dkbVar.A0();
                            dkbVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = dkb.H0(arrayList3, hashMap2);
                        o61Var.setLoading(true);
                        egb O1 = oj7.s1(dkbVar.a).O1();
                        ojb ojbVar = new ojb(xjbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = oj7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new xv9(ojbVar, (byte) 10));
                        return;
                    } else {
                        dkbVar.D1 = i5;
                        dkbVar.A0();
                        dkbVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                dkb dkbVar2 = xjbVar.a0;
                if (dkbVar2.E1) {
                    dkbVar2.C1 = 5;
                    dkbVar2.h1.E(1);
                    return;
                }
                dkb dkbVar3 = new dkb(xjbVar.getContext(), dkbVar2.H0);
                dkbVar3.L1 = new pjb(xjbVar, (byte) 1);
                dkbVar3.G1 = dkbVar2.G1;
                dkbVar3.show();
                return;
        }
    }
}
