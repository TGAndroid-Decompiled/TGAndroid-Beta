package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class uj5 implements rw9 {
    public final int a;
    public final yj5 b;
    public int c = -1;

    public uj5(yj5 yj5Var, int i) {
        this.b = yj5Var;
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
        u0f.f(z);
        yj5 yj5Var = this.b;
        yj5Var.g();
        yj5Var.b0.getClass();
        int[] iArr = yj5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (yj5Var.a0.contains(yj5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = yj5Var.e0;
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
        yj5 yj5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                yj5Var.B();
                return;
            } else if (i != -3) {
                yj5Var.B();
                yj5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        yj5Var.g();
        throw new IOException(uv6.o("Unable to bind a sample queue to TrackGroup with MIME type ", yj5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        np4 np4Var;
        if (this.c == -3) {
            ea3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            yj5 yj5Var = this.b;
            ArrayList arrayList = yj5Var.E;
            if (!yj5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((yi5) arrayList.get(i4)).w;
                        int length = yj5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (yj5Var.e0[i6] && yj5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    egc.Y(0, i4, arrayList);
                    yi5 yi5Var = (yi5) arrayList.get(0);
                    np4 np4Var2 = yi5Var.d;
                    if (!np4Var2.equals(yj5Var.X)) {
                        yj5Var.w.i(yj5Var.b, np4Var2, yi5Var.e, yi5Var.f, yi5Var.h);
                    }
                    yj5Var.X = np4Var2;
                }
                if (arrayList.isEmpty() || ((yi5) arrayList.get(0)).h()) {
                    int F = yj5Var.M[i2].F(ao4Var, ea3Var, i, yj5Var.k0);
                    if (F == -5) {
                        np4 np4Var3 = (np4) ao4Var.c;
                        np4Var3.getClass();
                        if (i2 == yj5Var.S) {
                            int b = que.b(yj5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((yi5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                np4Var = ((yi5) arrayList.get(i3)).d;
                            } else {
                                np4Var = yj5Var.W;
                                np4Var.getClass();
                            }
                            np4Var3 = np4Var3.d(np4Var);
                        }
                        ao4Var.c = np4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                yj5 yj5Var = this.b;
                if (yj5Var.z() || !yj5Var.M[i].A(yj5Var.k0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int n(long j) {
        Object next;
        Object obj;
        if (c()) {
            int i = this.c;
            yj5 yj5Var = this.b;
            if (!yj5Var.z()) {
                xj5 xj5Var = yj5Var.M[i];
                int x = xj5Var.x(j, yj5Var.k0);
                ArrayList arrayList = yj5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = b00.g(1, arrayList);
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
                yi5 yi5Var = (yi5) obj;
                if (yi5Var != null && !yi5Var.h()) {
                    x = Math.min(x, yi5Var.g(i) - xj5Var.v());
                }
                xj5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }
}
