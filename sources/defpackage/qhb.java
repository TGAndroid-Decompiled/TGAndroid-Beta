package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class qhb implements View.OnClickListener {
    public final byte a;
    public final xhb b;

    public qhb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void onClick(View view) {
        aib aibVar;
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = xhbVar.d;
                xo6 xo6Var = xhbVar.b;
                ArrayList arrayList = xhbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xo6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        xo6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                xhbVar.d0.C1.clear();
                xhbVar.y.d.a();
                xhbVar.g(true);
                xhbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = xhbVar.d;
                ArrayList arrayList3 = xhbVar.c;
                cib cibVar = xhbVar.d0;
                v61 v61Var = xhbVar.w;
                if (!v61Var.U) {
                    int i3 = cib.W1;
                    int i4 = cibVar.a;
                    HashMap hashMap3 = cibVar.n1;
                    ArrayList arrayList4 = cibVar.m1;
                    HashMap hashMap4 = cibVar.r1;
                    ArrayList arrayList5 = cibVar.q1;
                    gj7 w1 = gj7.w1(i4);
                    int i5 = xhbVar.a;
                    if (i5 == 5) {
                        phb phbVar = cibVar.O1;
                        if (phbVar != null) {
                            phbVar.a(arrayList3);
                        }
                        cibVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.id = new ArrayList<>();
                        tLMethod.id.addAll(arrayList3);
                        v61Var.setLoading(true);
                        ConnectionsManager.getInstance(cibVar.a).sendRequest(tLMethod, new ata(xhbVar, w1, (byte) 14));
                        return;
                    } else if (i5 == 0) {
                        int i6 = cibVar.G1;
                        if (i6 == 3) {
                            aibVar = new aib(cibVar.G1, cibVar.a, new ArrayList(cib.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = aibVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = aibVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            aibVar = new aib(i6, cibVar.a, cibVar.p1);
                        } else if (i6 == 4) {
                            aibVar = new aib(cibVar.G1, cibVar.a, new ArrayList(cib.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = aibVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = aibVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            aibVar = new aib(i6, cibVar.a, (ArrayList) null);
                        }
                        cibVar.C0(aibVar, new pe8(cibVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (cibVar.S1) {
                            cibVar.B0();
                            cibVar.C0(new aib(2, cibVar.a, arrayList3), new pe8(cibVar, (byte) 1), false);
                            return;
                        }
                        cibVar.B0();
                        cibVar.k1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (cibVar.S1) {
                            HashSet I0 = cib.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                cibVar.B0();
                                aib aibVar2 = new aib(3, cibVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = aibVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = aibVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                cibVar.C0(aibVar2, new ohb(xhbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!cib.I0(arrayList3, hashMap2).isEmpty()) {
                            cibVar.G1 = 3;
                            cibVar.B0();
                            cibVar.k1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = cib.I0(arrayList3, hashMap2);
                        v61Var.setLoading(true);
                        deb S1 = gj7.w1(cibVar.a).S1();
                        ohb ohbVar = new ohb(xhbVar, (byte) 2);
                        int i7 = S1.a;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.id = new ArrayList<>();
                        tLMethod2.my_stories_from = true;
                        HashSet hashSet = S1.L;
                        tLMethod2.limit = hashSet.size();
                        int size3 = S1.N - hashSet.size();
                        S1.N = size3;
                        if (size3 < 0) {
                            S1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = I02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            p5c n1 = gj7.w1(i7).n1(l.longValue());
                            if (!(n1 instanceof x5c)) {
                                hashSet.add(l);
                                tLMethod2.id.add(n1);
                            }
                        }
                        S1.N = hashSet.size() + S1.N;
                        tLMethod2.limit = Math.max(tLMethod2.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod2, new kpa(ohbVar, (byte) 7));
                        return;
                    } else {
                        cibVar.G1 = i5;
                        cibVar.B0();
                        cibVar.k1.E(0);
                        return;
                    }
                }
                return;
            default:
                cib cibVar2 = xhbVar.d0;
                if (cibVar2.H1) {
                    cibVar2.F1 = 5;
                    cibVar2.k1.E(1);
                    return;
                }
                cib cibVar3 = new cib(xhbVar.getContext(), cibVar2.K0);
                cibVar3.O1 = new phb(xhbVar, (byte) 1);
                cibVar3.J1 = cibVar2.J1;
                cibVar3.show();
                return;
        }
    }
}
