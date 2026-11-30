package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class hz0 implements Runnable {
    public final byte a;
    public final yz0 b;

    public hz0(yz0 yz0Var, byte b) {
        this.a = b;
        this.b = yz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        yz0 yz0Var = this.b;
        switch (b) {
            case 0:
                yz0Var.m = null;
                if (yz0Var.c == 1) {
                    yz0Var.y();
                    return;
                }
                return;
            case 1:
                yz0Var.O = null;
                yz0Var.u();
                return;
            case 2:
                yz0Var.O = null;
                yz0Var.u();
                return;
            case 3:
                yz0Var.O = null;
                yz0Var.u();
                return;
            case 4:
                yz0 yz0Var2 = this.b;
                w54[] w54VarArr = yz0Var2.z;
                yz0Var2.n = null;
                byte b2 = yz0Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = yz0Var2.d;
                    if (b2 == 2 && yz0Var2.t) {
                        w54 w54Var = w54VarArr[yz0Var2.y ? 1 : 0];
                        if (yz0Var2.o(w54Var)) {
                            long h = yz0Var2.a.h();
                            if (!yz0Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (oz0 oz0Var : treeMap.values()) {
                                    if (oz0Var.c != null && oz0Var.b > 1) {
                                        arrayList.add(oz0Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    oz0 oz0Var2 = (oz0) obj;
                                    int a = yz0Var2.a(w54Var, h, oz0Var2.f, oz0Var2.b, 1, oz0Var2.a);
                                    if (a >= 0) {
                                        oz0Var2.c.cancel();
                                        oz0Var2.c = null;
                                        yz0Var2.v--;
                                        oz0Var2.b = a;
                                        yz0Var2.p(oz0Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    oz0 oz0Var3 = (oz0) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (wz0 wz0Var : oz0Var3.k.values()) {
                                        vz0 l = yz0Var2.l(wz0Var.a);
                                        if (wz0Var.d != null && l != null && wz0Var.c > 0) {
                                            arrayList3.add(wz0Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        wz0 wz0Var2 = (wz0) arrayList3.get(i3);
                                        vz0 l2 = yz0Var2.l(wz0Var2.a);
                                        w54 w54Var2 = w54VarArr[yz0Var2.y ? 1 : 0];
                                        long j = wz0Var2.g;
                                        int i5 = size3;
                                        int i6 = wz0Var2.c;
                                        l2.getClass();
                                        int a2 = yz0Var2.a(w54Var2, h, j, i6, 0, oz0Var3.a);
                                        if (a2 >= 0) {
                                            yz0Var2.g(wz0Var2);
                                            wz0Var2.c = a2;
                                            yz0Var2.r(oz0Var3, wz0Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    yz0Var2.B();
                    return;
                }
                return;
            case 5:
                yz0Var.l = null;
                yz0Var.w();
                return;
            case 6:
                if (yz0Var.c == 0) {
                    yz0Var.a.c("start");
                    yz0Var.y();
                    return;
                }
                return;
            default:
                nz0 nz0Var = yz0Var.a;
                if (yz0Var.c == 3) {
                    long h2 = nz0Var.h() - yz0Var.o;
                    nz0Var.c("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        yz0Var.e(false);
                        yz0.d(yz0Var.l);
                        yz0Var.l = null;
                        yz0Var.y();
                        return;
                    }
                    yz0Var.c = (byte) 2;
                    yz0Var.e = yz0Var.b();
                    yz0Var.w();
                    return;
                }
                return;
        }
    }
}
