package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class d21 implements Runnable {
    public final byte a;
    public final u21 b;

    public d21(u21 u21Var, byte b) {
        this.a = b;
        this.b = u21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        u21 u21Var = this.b;
        switch (b) {
            case 0:
                u21Var.m = null;
                if (u21Var.c == 1) {
                    u21Var.y();
                    return;
                }
                return;
            case 1:
                u21Var.O = null;
                u21Var.u();
                return;
            case 2:
                u21Var.O = null;
                u21Var.u();
                return;
            case 3:
                u21Var.O = null;
                u21Var.u();
                return;
            case 4:
                u21 u21Var2 = this.b;
                lc4[] lc4VarArr = u21Var2.z;
                u21Var2.n = null;
                byte b2 = u21Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = u21Var2.d;
                    if (b2 == 2 && u21Var2.t) {
                        lc4 lc4Var = lc4VarArr[u21Var2.y ? 1 : 0];
                        if (u21Var2.o(lc4Var)) {
                            long h = u21Var2.a.h();
                            if (!u21Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (k21 k21Var : treeMap.values()) {
                                    if (k21Var.c != null && k21Var.b > 1) {
                                        arrayList.add(k21Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    k21 k21Var2 = (k21) obj;
                                    int a = u21Var2.a(lc4Var, h, k21Var2.f, k21Var2.b, 1, k21Var2.a);
                                    if (a >= 0) {
                                        k21Var2.c.cancel();
                                        k21Var2.c = null;
                                        u21Var2.v--;
                                        k21Var2.b = a;
                                        u21Var2.p(k21Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    k21 k21Var3 = (k21) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (s21 s21Var : k21Var3.k.values()) {
                                        r21 l = u21Var2.l(s21Var.a);
                                        if (s21Var.d != null && l != null && s21Var.c > 0) {
                                            arrayList3.add(s21Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        s21 s21Var2 = (s21) arrayList3.get(i3);
                                        r21 l2 = u21Var2.l(s21Var2.a);
                                        lc4 lc4Var2 = lc4VarArr[u21Var2.y ? 1 : 0];
                                        long j = s21Var2.g;
                                        int i5 = size3;
                                        int i6 = s21Var2.c;
                                        l2.getClass();
                                        int a2 = u21Var2.a(lc4Var2, h, j, i6, 0, k21Var3.a);
                                        if (a2 >= 0) {
                                            u21Var2.g(s21Var2);
                                            s21Var2.c = a2;
                                            u21Var2.r(k21Var3, s21Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    u21Var2.B();
                    return;
                }
                return;
            case 5:
                u21Var.l = null;
                u21Var.w();
                return;
            case 6:
                if (u21Var.c == 0) {
                    u21Var.a.a("start");
                    u21Var.y();
                    return;
                }
                return;
            default:
                j21 j21Var = u21Var.a;
                if (u21Var.c == 3) {
                    long h2 = j21Var.h() - u21Var.o;
                    j21Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        u21Var.e(false);
                        u21.d(u21Var.l);
                        u21Var.l = null;
                        u21Var.y();
                        return;
                    }
                    u21Var.c = (byte) 2;
                    u21Var.e = u21Var.b();
                    u21Var.w();
                    return;
                }
                return;
        }
    }
}
