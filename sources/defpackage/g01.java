package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class g01 implements Runnable {
    public final byte a;
    public final x01 b;

    public g01(x01 x01Var, byte b) {
        this.a = b;
        this.b = x01Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        x01 x01Var = this.b;
        switch (b) {
            case 0:
                x01Var.m = null;
                if (x01Var.c == 1) {
                    x01Var.y();
                    return;
                }
                return;
            case 1:
                x01Var.O = null;
                x01Var.u();
                return;
            case 2:
                x01Var.O = null;
                x01Var.u();
                return;
            case 3:
                x01Var.O = null;
                x01Var.u();
                return;
            case 4:
                x01 x01Var2 = this.b;
                p64[] p64VarArr = x01Var2.z;
                x01Var2.n = null;
                byte b2 = x01Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = x01Var2.d;
                    if (b2 == 2 && x01Var2.t) {
                        p64 p64Var = p64VarArr[x01Var2.y ? 1 : 0];
                        if (x01Var2.o(p64Var)) {
                            long h = x01Var2.a.h();
                            if (!x01Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (n01 n01Var : treeMap.values()) {
                                    if (n01Var.c != null && n01Var.b > 1) {
                                        arrayList.add(n01Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    n01 n01Var2 = (n01) obj;
                                    int a = x01Var2.a(p64Var, h, n01Var2.f, n01Var2.b, 1, n01Var2.a);
                                    if (a >= 0) {
                                        n01Var2.c.cancel();
                                        n01Var2.c = null;
                                        x01Var2.v--;
                                        n01Var2.b = a;
                                        x01Var2.p(n01Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    n01 n01Var3 = (n01) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (v01 v01Var : n01Var3.k.values()) {
                                        u01 l = x01Var2.l(v01Var.a);
                                        if (v01Var.d != null && l != null && v01Var.c > 0) {
                                            arrayList3.add(v01Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        v01 v01Var2 = (v01) arrayList3.get(i3);
                                        u01 l2 = x01Var2.l(v01Var2.a);
                                        p64 p64Var2 = p64VarArr[x01Var2.y ? 1 : 0];
                                        long j = v01Var2.g;
                                        int i5 = size3;
                                        int i6 = v01Var2.c;
                                        l2.getClass();
                                        int a2 = x01Var2.a(p64Var2, h, j, i6, 0, n01Var3.a);
                                        if (a2 >= 0) {
                                            x01Var2.g(v01Var2);
                                            v01Var2.c = a2;
                                            x01Var2.r(n01Var3, v01Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    x01Var2.B();
                    return;
                }
                return;
            case 5:
                x01Var.l = null;
                x01Var.w();
                return;
            case 6:
                if (x01Var.c == 0) {
                    x01Var.a.c("start");
                    x01Var.y();
                    return;
                }
                return;
            default:
                m01 m01Var = x01Var.a;
                if (x01Var.c == 3) {
                    long h2 = m01Var.h() - x01Var.o;
                    m01Var.c("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        x01Var.e(false);
                        x01.d(x01Var.l);
                        x01Var.l = null;
                        x01Var.y();
                        return;
                    }
                    x01Var.c = (byte) 2;
                    x01Var.e = x01Var.b();
                    x01Var.w();
                    return;
                }
                return;
        }
    }
}
