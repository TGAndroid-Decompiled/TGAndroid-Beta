package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class ll5 implements jy9 {
    public final int a;
    public final pl5 b;
    public int c = -1;

    public ll5(pl5 pl5Var, int i) {
        this.b = pl5Var;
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
        v2f.f(z);
        pl5 pl5Var = this.b;
        pl5Var.g();
        pl5Var.b0.getClass();
        int[] iArr = pl5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (pl5Var.a0.contains(pl5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = pl5Var.e0;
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
        pl5 pl5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                pl5Var.C();
                return;
            } else if (i != -3) {
                pl5Var.C();
                pl5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        pl5Var.g();
        throw new IOException(ig4.y("Unable to bind a sample queue to TrackGroup with MIME type ", pl5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean i() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                pl5 pl5Var = this.b;
                if (pl5Var.z() || !pl5Var.M[i].A(pl5Var.k0)) {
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
            pl5 pl5Var = this.b;
            if (!pl5Var.z()) {
                ol5 ol5Var = pl5Var.M[i];
                int x = ol5Var.x(j, pl5Var.k0);
                ArrayList arrayList = pl5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = z00.g(1, arrayList);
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
                pk5 pk5Var = (pk5) obj;
                if (pk5Var != null && !pk5Var.h()) {
                    x = Math.min(x, pk5Var.g(i) - ol5Var.v());
                }
                ol5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        cr4 cr4Var;
        if (this.c == -3) {
            rb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            pl5 pl5Var = this.b;
            ArrayList arrayList = pl5Var.E;
            if (!pl5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((pk5) arrayList.get(i4)).w;
                        int length = pl5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (pl5Var.e0[i6] && pl5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    gic.Y(0, i4, arrayList);
                    pk5 pk5Var = (pk5) arrayList.get(0);
                    cr4 cr4Var2 = pk5Var.d;
                    if (!cr4Var2.equals(pl5Var.X)) {
                        pl5Var.w.i(pl5Var.b, cr4Var2, pk5Var.e, pk5Var.f, pk5Var.h);
                    }
                    pl5Var.X = cr4Var2;
                }
                if (arrayList.isEmpty() || ((pk5) arrayList.get(0)).h()) {
                    int F = pl5Var.M[i2].F(dm4Var, rb3Var, i, pl5Var.k0);
                    if (F == -5) {
                        cr4 cr4Var3 = (cr4) dm4Var.c;
                        cr4Var3.getClass();
                        if (i2 == pl5Var.S) {
                            int b = twe.b(pl5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((pk5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                cr4Var = ((pk5) arrayList.get(i3)).d;
                            } else {
                                cr4Var = pl5Var.W;
                                cr4Var.getClass();
                            }
                            cr4Var3 = cr4Var3.d(cr4Var);
                        }
                        dm4Var.c = cr4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
