package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class shb implements View.OnClickListener {
    public final byte a;
    public final zhb b;

    public shb(zhb zhbVar, byte b) {
        this.a = b;
        this.b = zhbVar;
    }

    @Override
    public final void onClick(View view) {
        cib cibVar;
        byte b = this.a;
        zhb zhbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = zhbVar.d;
                vn6 vn6Var = zhbVar.b;
                ArrayList arrayList = zhbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    vn6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        vn6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                zhbVar.a0.z1.clear();
                zhbVar.y.d.a();
                zhbVar.g(true);
                zhbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = zhbVar.d;
                ArrayList arrayList3 = zhbVar.c;
                eib eibVar = zhbVar.a0;
                l61 l61Var = zhbVar.w;
                if (!l61Var.R) {
                    int i3 = eib.T1;
                    int i4 = eibVar.a;
                    HashMap hashMap3 = eibVar.k1;
                    ArrayList arrayList4 = eibVar.j1;
                    HashMap hashMap4 = eibVar.o1;
                    ArrayList arrayList5 = eibVar.n1;
                    li7 s1 = li7.s1(i4);
                    int i5 = zhbVar.a;
                    if (i5 == 5) {
                        rhb rhbVar = eibVar.L1;
                        if (rhbVar != null) {
                            rhbVar.a(arrayList3);
                        }
                        eibVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        l61Var.setLoading(true);
                        ConnectionsManager.getInstance(eibVar.a).sendRequest(tL_editCloseFriends, new g1b(zhbVar, s1, (byte) 10));
                        return;
                    } else if (i5 == 0) {
                        int i6 = eibVar.D1;
                        if (i6 == 3) {
                            cibVar = new cib(eibVar.D1, eibVar.a, new ArrayList(eib.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = cibVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = cibVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            cibVar = new cib(i6, eibVar.a, eibVar.m1);
                        } else if (i6 == 4) {
                            cibVar = new cib(eibVar.D1, eibVar.a, new ArrayList(eib.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = cibVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = cibVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            cibVar = new cib(i6, eibVar.a, (ArrayList) null);
                        }
                        eibVar.B0(cibVar, new nd8(eibVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (eibVar.P1) {
                            eibVar.A0();
                            eibVar.B0(new cib(2, eibVar.a, arrayList3), new nd8(eibVar, (byte) 1), false);
                            return;
                        }
                        eibVar.A0();
                        eibVar.h1.C(0);
                        return;
                    } else if (i5 == 3) {
                        if (eibVar.P1) {
                            HashSet H0 = eib.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                eibVar.A0();
                                cib cibVar2 = new cib(3, eibVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = cibVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = cibVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                eibVar.B0(cibVar2, new qhb(zhbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!eib.H0(arrayList3, hashMap2).isEmpty()) {
                            eibVar.D1 = 3;
                            eibVar.A0();
                            eibVar.h1.C(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = eib.H0(arrayList3, hashMap2);
                        l61Var.setLoading(true);
                        meb O1 = li7.s1(eibVar.a).O1();
                        qhb qhbVar = new qhb(zhbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = li7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new lu9(qhbVar, (byte) 10));
                        return;
                    } else {
                        eibVar.D1 = i5;
                        eibVar.A0();
                        eibVar.h1.C(0);
                        return;
                    }
                }
                return;
            default:
                eib eibVar2 = zhbVar.a0;
                if (eibVar2.E1) {
                    eibVar2.C1 = 5;
                    eibVar2.h1.C(1);
                    return;
                }
                eib eibVar3 = new eib(zhbVar.getContext(), eibVar2.H0);
                eibVar3.L1 = new rhb(zhbVar, (byte) 1);
                eibVar3.G1 = eibVar2.G1;
                eibVar3.show();
                return;
        }
    }
}
