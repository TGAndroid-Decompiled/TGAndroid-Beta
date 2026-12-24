package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class m01 implements Runnable {
    public final byte a;
    public final d11 b;

    public m01(d11 d11Var, byte b) {
        this.a = b;
        this.b = d11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        d11 d11Var = this.b;
        switch (b) {
            case 0:
                d11Var.m = null;
                if (d11Var.c == 1) {
                    d11Var.y();
                    return;
                }
                return;
            case 1:
                d11Var.O = null;
                d11Var.u();
                return;
            case 2:
                d11Var.O = null;
                d11Var.u();
                return;
            case 3:
                d11Var.O = null;
                d11Var.u();
                return;
            case 4:
                d11 d11Var2 = this.b;
                h84[] h84VarArr = d11Var2.z;
                d11Var2.n = null;
                byte b2 = d11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = d11Var2.d;
                    if (b2 == 2 && d11Var2.t) {
                        h84 h84Var = h84VarArr[d11Var2.y ? 1 : 0];
                        if (d11Var2.o(h84Var)) {
                            long h = d11Var2.a.h();
                            if (!d11Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (t01 t01Var : treeMap.values()) {
                                    if (t01Var.c != null && t01Var.b > 1) {
                                        arrayList.add(t01Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    t01 t01Var2 = (t01) obj;
                                    int a = d11Var2.a(h84Var, h, t01Var2.f, t01Var2.b, 1, t01Var2.a);
                                    if (a >= 0) {
                                        t01Var2.c.cancel();
                                        t01Var2.c = null;
                                        d11Var2.v--;
                                        t01Var2.b = a;
                                        d11Var2.p(t01Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    t01 t01Var3 = (t01) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (b11 b11Var : t01Var3.k.values()) {
                                        a11 l = d11Var2.l(b11Var.a);
                                        if (b11Var.d != null && l != null && b11Var.c > 0) {
                                            arrayList3.add(b11Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        b11 b11Var2 = (b11) arrayList3.get(i3);
                                        a11 l2 = d11Var2.l(b11Var2.a);
                                        h84 h84Var2 = h84VarArr[d11Var2.y ? 1 : 0];
                                        long j = b11Var2.g;
                                        int i5 = size3;
                                        int i6 = b11Var2.c;
                                        l2.getClass();
                                        int a2 = d11Var2.a(h84Var2, h, j, i6, 0, t01Var3.a);
                                        if (a2 >= 0) {
                                            d11Var2.g(b11Var2);
                                            b11Var2.c = a2;
                                            d11Var2.r(t01Var3, b11Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    d11Var2.B();
                    return;
                }
                return;
            case 5:
                d11Var.l = null;
                d11Var.w();
                return;
            case 6:
                if (d11Var.c == 0) {
                    d11Var.a.a("start");
                    d11Var.y();
                    return;
                }
                return;
            default:
                s01 s01Var = d11Var.a;
                if (d11Var.c == 3) {
                    long h2 = s01Var.h() - d11Var.o;
                    s01Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        d11Var.e(false);
                        d11.d(d11Var.l);
                        d11Var.l = null;
                        d11Var.y();
                        return;
                    }
                    d11Var.c = (byte) 2;
                    d11Var.e = d11Var.b();
                    d11Var.w();
                    return;
                }
                return;
        }
    }
}
