package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class bo5 implements y1a {
    public final int a;
    public final fo5 b;
    public int c = -1;

    public bo5(fo5 fo5Var, int i) {
        this.b = fo5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final void b() {
        int i = this.c;
        fo5 fo5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                fo5Var.F();
                return;
            } else if (i != -3) {
                fo5Var.F();
                fo5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        fo5Var.b();
        throw new IOException(jo4.x("Unable to bind a sample queue to TrackGroup with MIME type ", fo5Var.Z.a(this.a).d[0].t, "."));
    }

    public final void c() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        fo5 fo5Var = this.b;
        fo5Var.b();
        fo5Var.b0.getClass();
        int[] iArr = fo5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (fo5Var.a0.contains(fo5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = fo5Var.e0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean d() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (d()) {
                int i = this.c;
                fo5 fo5Var = this.b;
                if (fo5Var.D() || !fo5Var.M[i].A(fo5Var.k0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int o(long j) {
        Object next;
        Object obj;
        if (d()) {
            int i = this.c;
            fo5 fo5Var = this.b;
            if (!fo5Var.D()) {
                eo5 eo5Var = fo5Var.M[i];
                int x = eo5Var.x(j, fo5Var.k0);
                ArrayList arrayList = fo5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = o40.h(1, arrayList);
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
                fn5 fn5Var = (fn5) obj;
                if (fn5Var != null && !fn5Var.h()) {
                    x = Math.min(x, fn5Var.g(i) - eo5Var.v());
                }
                eo5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        is4 is4Var;
        if (this.c == -3) {
            nc3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            fo5 fo5Var = this.b;
            ArrayList arrayList = fo5Var.E;
            if (!fo5Var.D()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((fn5) arrayList.get(i4)).w;
                        int length = fo5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (fo5Var.e0[i6] && fo5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    pmc.Y(0, i4, arrayList);
                    fn5 fn5Var = (fn5) arrayList.get(0);
                    is4 is4Var2 = fn5Var.d;
                    if (!is4Var2.equals(fo5Var.X)) {
                        fo5Var.w.i(fo5Var.b, is4Var2, fn5Var.e, fn5Var.f, fn5Var.h);
                    }
                    fo5Var.X = is4Var2;
                }
                if (arrayList.isEmpty() || ((fn5) arrayList.get(0)).h()) {
                    int F = fo5Var.M[i2].F(rq4Var, nc3Var, i, fo5Var.k0);
                    if (F == -5) {
                        is4 is4Var3 = (is4) rq4Var.c;
                        is4Var3.getClass();
                        if (i2 == fo5Var.S) {
                            int b = h1f.b(fo5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((fn5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                is4Var = ((fn5) arrayList.get(i3)).d;
                            } else {
                                is4Var = fo5Var.W;
                                is4Var.getClass();
                            }
                            is4Var3 = is4Var3.d(is4Var);
                        }
                        rq4Var.c = is4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
