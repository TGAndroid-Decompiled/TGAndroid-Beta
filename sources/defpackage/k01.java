package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class k01 implements Runnable {
    public final byte a;
    public final b11 b;

    public k01(b11 b11Var, byte b) {
        this.a = b;
        this.b = b11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        b11 b11Var = this.b;
        switch (b) {
            case 0:
                b11Var.m = null;
                if (b11Var.c == 1) {
                    b11Var.y();
                    return;
                }
                return;
            case 1:
                b11Var.O = null;
                b11Var.u();
                return;
            case 2:
                b11Var.O = null;
                b11Var.u();
                return;
            case 3:
                b11Var.O = null;
                b11Var.u();
                return;
            case 4:
                b11 b11Var2 = this.b;
                q74[] q74VarArr = b11Var2.z;
                b11Var2.n = null;
                byte b2 = b11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = b11Var2.d;
                    if (b2 == 2 && b11Var2.t) {
                        q74 q74Var = q74VarArr[b11Var2.y ? 1 : 0];
                        if (b11Var2.o(q74Var)) {
                            long h = b11Var2.a.h();
                            if (!b11Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (r01 r01Var : treeMap.values()) {
                                    if (r01Var.c != null && r01Var.b > 1) {
                                        arrayList.add(r01Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    r01 r01Var2 = (r01) obj;
                                    int a = b11Var2.a(q74Var, h, r01Var2.f, r01Var2.b, 1, r01Var2.a);
                                    if (a >= 0) {
                                        r01Var2.c.cancel();
                                        r01Var2.c = null;
                                        b11Var2.v--;
                                        r01Var2.b = a;
                                        b11Var2.p(r01Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    r01 r01Var3 = (r01) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (z01 z01Var : r01Var3.k.values()) {
                                        y01 l = b11Var2.l(z01Var.a);
                                        if (z01Var.d != null && l != null && z01Var.c > 0) {
                                            arrayList3.add(z01Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        z01 z01Var2 = (z01) arrayList3.get(i3);
                                        y01 l2 = b11Var2.l(z01Var2.a);
                                        q74 q74Var2 = q74VarArr[b11Var2.y ? 1 : 0];
                                        long j = z01Var2.g;
                                        int i5 = size3;
                                        int i6 = z01Var2.c;
                                        l2.getClass();
                                        int a2 = b11Var2.a(q74Var2, h, j, i6, 0, r01Var3.a);
                                        if (a2 >= 0) {
                                            b11Var2.g(z01Var2);
                                            z01Var2.c = a2;
                                            b11Var2.r(r01Var3, z01Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    b11Var2.B();
                    return;
                }
                return;
            case 5:
                b11Var.l = null;
                b11Var.w();
                return;
            case 6:
                if (b11Var.c == 0) {
                    b11Var.a.a("start");
                    b11Var.y();
                    return;
                }
                return;
            default:
                q01 q01Var = b11Var.a;
                if (b11Var.c == 3) {
                    long h2 = q01Var.h() - b11Var.o;
                    q01Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        b11Var.e(false);
                        b11.d(b11Var.l);
                        b11Var.l = null;
                        b11Var.y();
                        return;
                    }
                    b11Var.c = (byte) 2;
                    b11Var.e = b11Var.b();
                    b11Var.w();
                    return;
                }
                return;
        }
    }
}
