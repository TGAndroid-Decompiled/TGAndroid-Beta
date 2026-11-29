package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class lj5 implements tv9 {
    public final int a;
    public final pj5 b;
    public int c = -1;

    public lj5(pj5 pj5Var, int i) {
        this.b = pj5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        pj5 pj5Var = this.b;
        pj5Var.g();
        pj5Var.b0.getClass();
        int[] iArr = pj5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (pj5Var.a0.contains(pj5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = pj5Var.e0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean c() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    @Override
    public final void g() {
        int i = this.c;
        pj5 pj5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                pj5Var.C();
                return;
            } else if (i != -3) {
                pj5Var.C();
                pj5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        pj5Var.g();
        throw new IOException(te4.y("Unable to bind a sample queue to TrackGroup with MIME type ", pj5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean i() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                pj5 pj5Var = this.b;
                if (pj5Var.z() || !pj5Var.M[i].A(pj5Var.k0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int m(long j) {
        Object next;
        Object obj;
        if (c()) {
            int i = this.c;
            pj5 pj5Var = this.b;
            if (!pj5Var.z()) {
                oj5 oj5Var = pj5Var.M[i];
                int x = oj5Var.x(j, pj5Var.k0);
                ArrayList arrayList = pj5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = b10.g(1, arrayList);
                    }
                    obj = null;
                } else {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        do {
                            next = it.next();
                        } while (it.hasNext());
                        obj = next;
                    }
                    obj = null;
                }
                pi5 pi5Var = (pi5) obj;
                if (pi5Var != null && !pi5Var.h()) {
                    x = Math.min(x, pi5Var.g(i) - oj5Var.v());
                }
                oj5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        np4 np4Var;
        if (this.c == -3) {
            ab3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            pj5 pj5Var = this.b;
            ArrayList arrayList = pj5Var.E;
            if (!pj5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((pi5) arrayList.get(i4)).w;
                        int length = pj5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (pj5Var.e0[i6] && pj5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    ifc.Y(0, i4, arrayList);
                    pi5 pi5Var = (pi5) arrayList.get(0);
                    np4 np4Var2 = pi5Var.d;
                    if (!np4Var2.equals(pj5Var.X)) {
                        pj5Var.w.i(pj5Var.b, np4Var2, pi5Var.e, pi5Var.f, pi5Var.h);
                    }
                    pj5Var.X = np4Var2;
                }
                if (arrayList.isEmpty() || ((pi5) arrayList.get(0)).h()) {
                    int F = pj5Var.M[i2].F(pk4Var, ab3Var, i, pj5Var.k0);
                    if (F == -5) {
                        np4 np4Var3 = (np4) pk4Var.c;
                        np4Var3.getClass();
                        if (i2 == pj5Var.S) {
                            int b = ite.b(pj5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((pi5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                np4Var = ((pi5) arrayList.get(i3)).d;
                            } else {
                                np4Var = pj5Var.W;
                                np4Var.getClass();
                            }
                            np4Var3 = np4Var3.d(np4Var);
                        }
                        pk4Var.c = np4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
