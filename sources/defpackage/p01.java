package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class p01 implements Runnable {
    public final byte a;
    public final g11 b;

    public p01(g11 g11Var, byte b) {
        this.a = b;
        this.b = g11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        g11 g11Var = this.b;
        switch (b) {
            case 0:
                g11Var.m = null;
                if (g11Var.c == 1) {
                    g11Var.y();
                    return;
                }
                return;
            case 1:
                g11Var.O = null;
                g11Var.u();
                return;
            case 2:
                g11Var.O = null;
                g11Var.u();
                return;
            case 3:
                g11Var.O = null;
                g11Var.u();
                return;
            case 4:
                g11 g11Var2 = this.b;
                j84[] j84VarArr = g11Var2.z;
                g11Var2.n = null;
                byte b2 = g11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = g11Var2.d;
                    if (b2 == 2 && g11Var2.t) {
                        j84 j84Var = j84VarArr[g11Var2.y ? 1 : 0];
                        if (g11Var2.o(j84Var)) {
                            long h = g11Var2.a.h();
                            if (!g11Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (w01 w01Var : treeMap.values()) {
                                    if (w01Var.c != null && w01Var.b > 1) {
                                        arrayList.add(w01Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    w01 w01Var2 = (w01) obj;
                                    int a = g11Var2.a(j84Var, h, w01Var2.f, w01Var2.b, 1, w01Var2.a);
                                    if (a >= 0) {
                                        w01Var2.c.cancel();
                                        w01Var2.c = null;
                                        g11Var2.v--;
                                        w01Var2.b = a;
                                        g11Var2.p(w01Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    w01 w01Var3 = (w01) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (e11 e11Var : w01Var3.k.values()) {
                                        d11 l = g11Var2.l(e11Var.a);
                                        if (e11Var.d != null && l != null && e11Var.c > 0) {
                                            arrayList3.add(e11Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        e11 e11Var2 = (e11) arrayList3.get(i3);
                                        d11 l2 = g11Var2.l(e11Var2.a);
                                        j84 j84Var2 = j84VarArr[g11Var2.y ? 1 : 0];
                                        long j = e11Var2.g;
                                        int i5 = size3;
                                        int i6 = e11Var2.c;
                                        l2.getClass();
                                        int a2 = g11Var2.a(j84Var2, h, j, i6, 0, w01Var3.a);
                                        if (a2 >= 0) {
                                            g11Var2.g(e11Var2);
                                            e11Var2.c = a2;
                                            g11Var2.r(w01Var3, e11Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    g11Var2.B();
                    return;
                }
                return;
            case 5:
                g11Var.l = null;
                g11Var.w();
                return;
            case 6:
                if (g11Var.c == 0) {
                    g11Var.a.a("start");
                    g11Var.y();
                    return;
                }
                return;
            default:
                v01 v01Var = g11Var.a;
                if (g11Var.c == 3) {
                    long h2 = v01Var.h() - g11Var.o;
                    v01Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        g11Var.e(false);
                        g11.d(g11Var.l);
                        g11Var.l = null;
                        g11Var.y();
                        return;
                    }
                    g11Var.c = (byte) 2;
                    g11Var.e = g11Var.b();
                    g11Var.w();
                    return;
                }
                return;
        }
    }
}
