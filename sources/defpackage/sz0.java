package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class sz0 implements Runnable {
    public final byte a;
    public final j01 b;

    public sz0(j01 j01Var, byte b) {
        this.a = b;
        this.b = j01Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        j01 j01Var = this.b;
        switch (b) {
            case 0:
                j01Var.m = null;
                if (j01Var.c == 1) {
                    j01Var.y();
                    return;
                }
                return;
            case 1:
                j01Var.O = null;
                j01Var.u();
                return;
            case 2:
                j01Var.O = null;
                j01Var.u();
                return;
            case 3:
                j01Var.O = null;
                j01Var.u();
                return;
            case 4:
                j01 j01Var2 = this.b;
                r64[] r64VarArr = j01Var2.z;
                j01Var2.n = null;
                byte b2 = j01Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = j01Var2.d;
                    if (b2 == 2 && j01Var2.t) {
                        r64 r64Var = r64VarArr[j01Var2.y ? 1 : 0];
                        if (j01Var2.o(r64Var)) {
                            long h = j01Var2.a.h();
                            if (!j01Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (zz0 zz0Var : treeMap.values()) {
                                    if (zz0Var.c != null && zz0Var.b > 1) {
                                        arrayList.add(zz0Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    zz0 zz0Var2 = (zz0) obj;
                                    int a = j01Var2.a(r64Var, h, zz0Var2.f, zz0Var2.b, 1, zz0Var2.a);
                                    if (a >= 0) {
                                        zz0Var2.c.cancel();
                                        zz0Var2.c = null;
                                        j01Var2.v--;
                                        zz0Var2.b = a;
                                        j01Var2.p(zz0Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    zz0 zz0Var3 = (zz0) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (h01 h01Var : zz0Var3.k.values()) {
                                        g01 l = j01Var2.l(h01Var.a);
                                        if (h01Var.d != null && l != null && h01Var.c > 0) {
                                            arrayList3.add(h01Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        h01 h01Var2 = (h01) arrayList3.get(i3);
                                        g01 l2 = j01Var2.l(h01Var2.a);
                                        r64 r64Var2 = r64VarArr[j01Var2.y ? 1 : 0];
                                        long j = h01Var2.g;
                                        int i5 = size3;
                                        int i6 = h01Var2.c;
                                        l2.getClass();
                                        int a2 = j01Var2.a(r64Var2, h, j, i6, 0, zz0Var3.a);
                                        if (a2 >= 0) {
                                            j01Var2.g(h01Var2);
                                            h01Var2.c = a2;
                                            j01Var2.r(zz0Var3, h01Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    j01Var2.B();
                    return;
                }
                return;
            case 5:
                j01Var.l = null;
                j01Var.w();
                return;
            case 6:
                if (j01Var.c == 0) {
                    j01Var.a.c("start");
                    j01Var.y();
                    return;
                }
                return;
            default:
                yz0 yz0Var = j01Var.a;
                if (j01Var.c == 3) {
                    long h2 = yz0Var.h() - j01Var.o;
                    yz0Var.c("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        j01Var.e(false);
                        j01.d(j01Var.l);
                        j01Var.l = null;
                        j01Var.y();
                        return;
                    }
                    j01Var.c = (byte) 2;
                    j01Var.e = j01Var.b();
                    j01Var.w();
                    return;
                }
                return;
        }
    }
}
