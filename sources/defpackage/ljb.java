package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ljb implements View.OnClickListener {
    public final byte a;
    public final sjb b;

    public ljb(sjb sjbVar, byte b) {
        this.a = b;
        this.b = sjbVar;
    }

    @Override
    public final void onClick(View view) {
        vjb vjbVar;
        byte b = this.a;
        sjb sjbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = sjbVar.d;
                sp6 sp6Var = sjbVar.b;
                ArrayList arrayList = sjbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sp6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        sp6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                sjbVar.d0.C1.clear();
                sjbVar.y.d.a();
                sjbVar.g(true);
                sjbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = sjbVar.d;
                ArrayList arrayList3 = sjbVar.c;
                xjb xjbVar = sjbVar.d0;
                w61 w61Var = sjbVar.w;
                if (!w61Var.U) {
                    int i3 = xjb.W1;
                    int i4 = xjbVar.a;
                    HashMap hashMap3 = xjbVar.n1;
                    ArrayList arrayList4 = xjbVar.m1;
                    HashMap hashMap4 = xjbVar.r1;
                    ArrayList arrayList5 = xjbVar.q1;
                    mk7 w1 = mk7.w1(i4);
                    int i5 = sjbVar.a;
                    if (i5 == 5) {
                        kjb kjbVar = xjbVar.O1;
                        if (kjbVar != null) {
                            kjbVar.a(arrayList3);
                        }
                        xjbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.id = new ArrayList<>();
                        tLMethod.id.addAll(arrayList3);
                        w61Var.setLoading(true);
                        ConnectionsManager.getInstance(xjbVar.a).sendRequest(tLMethod, new sua(sjbVar, w1, (byte) 15));
                        return;
                    } else if (i5 == 0) {
                        int i6 = xjbVar.G1;
                        if (i6 == 3) {
                            vjbVar = new vjb(xjbVar.G1, xjbVar.a, new ArrayList(xjb.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = vjbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = vjbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            vjbVar = new vjb(i6, xjbVar.a, xjbVar.p1);
                        } else if (i6 == 4) {
                            vjbVar = new vjb(xjbVar.G1, xjbVar.a, new ArrayList(xjb.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = vjbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = vjbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            vjbVar = new vjb(i6, xjbVar.a, (ArrayList) null);
                        }
                        xjbVar.C0(vjbVar, new hg8(xjbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (xjbVar.S1) {
                            xjbVar.B0();
                            xjbVar.C0(new vjb(2, xjbVar.a, arrayList3), new hg8(xjbVar, (byte) 1), false);
                            return;
                        }
                        xjbVar.B0();
                        xjbVar.k1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (xjbVar.S1) {
                            HashSet I0 = xjb.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                xjbVar.B0();
                                vjb vjbVar2 = new vjb(3, xjbVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = vjbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = vjbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                xjbVar.C0(vjbVar2, new jjb(sjbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!xjb.I0(arrayList3, hashMap2).isEmpty()) {
                            xjbVar.G1 = 3;
                            xjbVar.B0();
                            xjbVar.k1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = xjb.I0(arrayList3, hashMap2);
                        w61Var.setLoading(true);
                        xfb S1 = mk7.w1(xjbVar.a).S1();
                        jjb jjbVar = new jjb(sjbVar, (byte) 2);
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
                            g8c n1 = mk7.w1(i7).n1(l.longValue());
                            if (!(n1 instanceof o8c)) {
                                hashSet.add(l);
                                tLMethod2.id.add(n1);
                            }
                        }
                        S1.N = hashSet.size() + S1.N;
                        tLMethod2.limit = Math.max(tLMethod2.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod2, new dra(jjbVar, (byte) 7));
                        return;
                    } else {
                        xjbVar.G1 = i5;
                        xjbVar.B0();
                        xjbVar.k1.E(0);
                        return;
                    }
                }
                return;
            default:
                xjb xjbVar2 = sjbVar.d0;
                if (xjbVar2.H1) {
                    xjbVar2.F1 = 5;
                    xjbVar2.k1.E(1);
                    return;
                }
                xjb xjbVar3 = new xjb(sjbVar.getContext(), xjbVar2.K0);
                xjbVar3.O1 = new kjb(sjbVar, (byte) 1);
                xjbVar3.J1 = xjbVar2.J1;
                xjbVar3.show();
                return;
        }
    }
}
