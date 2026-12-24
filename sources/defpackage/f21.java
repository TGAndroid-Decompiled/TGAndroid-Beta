package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class f21 implements Runnable {
    public final byte a;
    public final w21 b;

    public f21(w21 w21Var, byte b) {
        this.a = b;
        this.b = w21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        w21 w21Var = this.b;
        switch (b) {
            case 0:
                w21Var.m = null;
                if (w21Var.c == 1) {
                    w21Var.y();
                    return;
                }
                return;
            case 1:
                w21Var.O = null;
                w21Var.u();
                return;
            case 2:
                w21Var.O = null;
                w21Var.u();
                return;
            case 3:
                w21Var.O = null;
                w21Var.u();
                return;
            case 4:
                w21 w21Var2 = this.b;
                nc4[] nc4VarArr = w21Var2.z;
                w21Var2.n = null;
                byte b2 = w21Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = w21Var2.d;
                    if (b2 == 2 && w21Var2.t) {
                        nc4 nc4Var = nc4VarArr[w21Var2.y ? 1 : 0];
                        if (w21Var2.o(nc4Var)) {
                            long h = w21Var2.a.h();
                            if (!w21Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (m21 m21Var : treeMap.values()) {
                                    if (m21Var.c != null && m21Var.b > 1) {
                                        arrayList.add(m21Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    m21 m21Var2 = (m21) obj;
                                    int a = w21Var2.a(nc4Var, h, m21Var2.f, m21Var2.b, 1, m21Var2.a);
                                    if (a >= 0) {
                                        m21Var2.c.cancel();
                                        m21Var2.c = null;
                                        w21Var2.v--;
                                        m21Var2.b = a;
                                        w21Var2.p(m21Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    m21 m21Var3 = (m21) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (u21 u21Var : m21Var3.k.values()) {
                                        t21 l = w21Var2.l(u21Var.a);
                                        if (u21Var.d != null && l != null && u21Var.c > 0) {
                                            arrayList3.add(u21Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        u21 u21Var2 = (u21) arrayList3.get(i3);
                                        t21 l2 = w21Var2.l(u21Var2.a);
                                        nc4 nc4Var2 = nc4VarArr[w21Var2.y ? 1 : 0];
                                        long j = u21Var2.g;
                                        int i5 = size3;
                                        int i6 = u21Var2.c;
                                        l2.getClass();
                                        int a2 = w21Var2.a(nc4Var2, h, j, i6, 0, m21Var3.a);
                                        if (a2 >= 0) {
                                            w21Var2.g(u21Var2);
                                            u21Var2.c = a2;
                                            w21Var2.r(m21Var3, u21Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    w21Var2.B();
                    return;
                }
                return;
            case 5:
                w21Var.l = null;
                w21Var.w();
                return;
            case 6:
                if (w21Var.c == 0) {
                    w21Var.a.a("start");
                    w21Var.y();
                    return;
                }
                return;
            default:
                l21 l21Var = w21Var.a;
                if (w21Var.c == 3) {
                    long h2 = l21Var.h() - w21Var.o;
                    l21Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        w21Var.e(false);
                        w21.d(w21Var.l);
                        w21Var.l = null;
                        w21Var.y();
                        return;
                    }
                    w21Var.c = (byte) 2;
                    w21Var.e = w21Var.b();
                    w21Var.w();
                    return;
                }
                return;
        }
    }
}
