package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class n01 implements Runnable {
    public final byte a;
    public final e11 b;

    public n01(e11 e11Var, byte b) {
        this.a = b;
        this.b = e11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        e11 e11Var = this.b;
        switch (b) {
            case 0:
                e11Var.m = null;
                if (e11Var.c == 1) {
                    e11Var.y();
                    return;
                }
                return;
            case 1:
                e11Var.O = null;
                e11Var.u();
                return;
            case 2:
                e11Var.O = null;
                e11Var.u();
                return;
            case 3:
                e11Var.O = null;
                e11Var.u();
                return;
            case 4:
                e11 e11Var2 = this.b;
                r64[] r64VarArr = e11Var2.z;
                e11Var2.n = null;
                byte b2 = e11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = e11Var2.d;
                    if (b2 == 2 && e11Var2.t) {
                        r64 r64Var = r64VarArr[e11Var2.y ? 1 : 0];
                        if (e11Var2.o(r64Var)) {
                            long h = e11Var2.a.h();
                            if (!e11Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (u01 u01Var : treeMap.values()) {
                                    if (u01Var.c != null && u01Var.b > 1) {
                                        arrayList.add(u01Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    u01 u01Var2 = (u01) obj;
                                    int a = e11Var2.a(r64Var, h, u01Var2.f, u01Var2.b, 1, u01Var2.a);
                                    if (a >= 0) {
                                        u01Var2.c.cancel();
                                        u01Var2.c = null;
                                        e11Var2.v--;
                                        u01Var2.b = a;
                                        e11Var2.p(u01Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    u01 u01Var3 = (u01) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (c11 c11Var : u01Var3.k.values()) {
                                        b11 l = e11Var2.l(c11Var.a);
                                        if (c11Var.d != null && l != null && c11Var.c > 0) {
                                            arrayList3.add(c11Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        c11 c11Var2 = (c11) arrayList3.get(i3);
                                        b11 l2 = e11Var2.l(c11Var2.a);
                                        r64 r64Var2 = r64VarArr[e11Var2.y ? 1 : 0];
                                        long j = c11Var2.g;
                                        int i5 = size3;
                                        int i6 = c11Var2.c;
                                        l2.getClass();
                                        int a2 = e11Var2.a(r64Var2, h, j, i6, 0, u01Var3.a);
                                        if (a2 >= 0) {
                                            e11Var2.g(c11Var2);
                                            c11Var2.c = a2;
                                            e11Var2.r(u01Var3, c11Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    e11Var2.B();
                    return;
                }
                return;
            case 5:
                e11Var.l = null;
                e11Var.w();
                return;
            case 6:
                if (e11Var.c == 0) {
                    e11Var.a.d("start");
                    e11Var.y();
                    return;
                }
                return;
            default:
                t01 t01Var = e11Var.a;
                if (e11Var.c == 3) {
                    long h2 = t01Var.h() - e11Var.o;
                    t01Var.d("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        e11Var.e(false);
                        e11.d(e11Var.l);
                        e11Var.l = null;
                        e11Var.y();
                        return;
                    }
                    e11Var.c = (byte) 2;
                    e11Var.e = e11Var.b();
                    e11Var.w();
                    return;
                }
                return;
        }
    }
}
