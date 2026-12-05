package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class tgb implements View.OnClickListener {
    public final byte a;
    public final ahb b;

    public tgb(ahb ahbVar, byte b) {
        this.a = b;
        this.b = ahbVar;
    }

    @Override
    public final void onClick(View view) {
        dhb dhbVar;
        byte b = this.a;
        ahb ahbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = ahbVar.d;
                lm6 lm6Var = ahbVar.b;
                ArrayList arrayList = ahbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    lm6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        lm6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                ahbVar.a0.z1.clear();
                ahbVar.y.d.a();
                ahbVar.g(true);
                ahbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = ahbVar.d;
                ArrayList arrayList3 = ahbVar.c;
                fhb fhbVar = ahbVar.a0;
                b61 b61Var = ahbVar.w;
                if (!b61Var.R) {
                    int i3 = fhb.T1;
                    int i4 = fhbVar.a;
                    HashMap hashMap3 = fhbVar.k1;
                    ArrayList arrayList4 = fhbVar.j1;
                    HashMap hashMap4 = fhbVar.o1;
                    ArrayList arrayList5 = fhbVar.n1;
                    kh7 s1 = kh7.s1(i4);
                    int i5 = ahbVar.a;
                    if (i5 == 5) {
                        sgb sgbVar = fhbVar.L1;
                        if (sgbVar != null) {
                            sgbVar.a(arrayList3);
                        }
                        fhbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        b61Var.setLoading(true);
                        ConnectionsManager.getInstance(fhbVar.a).sendRequest(tL_editCloseFriends, new oza(ahbVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = fhbVar.D1;
                        if (i6 == 3) {
                            dhbVar = new dhb(fhbVar.D1, fhbVar.a, new ArrayList(fhb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = dhbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = dhbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            dhbVar = new dhb(i6, fhbVar.a, fhbVar.m1);
                        } else if (i6 == 4) {
                            dhbVar = new dhb(fhbVar.D1, fhbVar.a, new ArrayList(fhb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = dhbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = dhbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            dhbVar = new dhb(i6, fhbVar.a, (ArrayList) null);
                        }
                        fhbVar.B0(dhbVar, new kc8(fhbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (fhbVar.P1) {
                            fhbVar.A0();
                            fhbVar.B0(new dhb(2, fhbVar.a, arrayList3), new kc8(fhbVar, (byte) 1), false);
                            return;
                        }
                        fhbVar.A0();
                        fhbVar.h1.D(0);
                        return;
                    } else if (i5 == 3) {
                        if (fhbVar.P1) {
                            HashSet H0 = fhb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                fhbVar.A0();
                                dhb dhbVar2 = new dhb(3, fhbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = dhbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = dhbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                fhbVar.B0(dhbVar2, new rgb(ahbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!fhb.H0(arrayList3, hashMap2).isEmpty()) {
                            fhbVar.D1 = 3;
                            fhbVar.A0();
                            fhbVar.h1.D(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = fhb.H0(arrayList3, hashMap2);
                        b61Var.setLoading(true);
                        mdb O1 = kh7.s1(fhbVar.a).O1();
                        rgb rgbVar = new rgb(ahbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = kh7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new lt9(rgbVar, (byte) 11));
                        return;
                    } else {
                        fhbVar.D1 = i5;
                        fhbVar.A0();
                        fhbVar.h1.D(0);
                        return;
                    }
                }
                return;
            default:
                fhb fhbVar2 = ahbVar.a0;
                if (fhbVar2.E1) {
                    fhbVar2.C1 = 5;
                    fhbVar2.h1.D(1);
                    return;
                }
                fhb fhbVar3 = new fhb(ahbVar.getContext(), fhbVar2.H0);
                fhbVar3.L1 = new sgb(ahbVar, (byte) 1);
                fhbVar3.G1 = fhbVar2.G1;
                fhbVar3.show();
                return;
        }
    }
}
