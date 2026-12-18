package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class vs5 implements o9a {
    public final int a;
    public final zs5 b;
    public int c = -1;

    public vs5(zs5 zs5Var, int i) {
        this.b = zs5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        ew4 ew4Var;
        if (this.c == -3) {
            xd3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            zs5 zs5Var = this.b;
            ArrayList arrayList = zs5Var.H;
            if (!zs5Var.B()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((zr5) arrayList.get(i4)).w;
                        int length = zs5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (zs5Var.h0[i6] && zs5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    ovc.d0(0, i4, arrayList);
                    zr5 zr5Var = (zr5) arrayList.get(0);
                    ew4 ew4Var2 = zr5Var.d;
                    if (!ew4Var2.equals(zs5Var.a0)) {
                        zs5Var.w.j(zs5Var.b, ew4Var2, zr5Var.e, zr5Var.f, zr5Var.h);
                    }
                    zs5Var.a0 = ew4Var2;
                }
                if (arrayList.isEmpty() || ((zr5) arrayList.get(0)).h()) {
                    int F = zs5Var.P[i2].F(bb4Var, xd3Var, i, zs5Var.n0);
                    if (F == -5) {
                        ew4 ew4Var3 = (ew4) bb4Var.c;
                        ew4Var3.getClass();
                        if (i2 == zs5Var.V) {
                            int b = bcf.b(zs5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((zr5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                ew4Var = ((zr5) arrayList.get(i3)).d;
                            } else {
                                ew4Var = zs5Var.Z;
                                ew4Var.getClass();
                            }
                            ew4Var3 = ew4Var3.e(ew4Var);
                        }
                        bb4Var.c = ew4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }

    public final void c() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        zs5 zs5Var = this.b;
        zs5Var.b();
        zs5Var.e0.getClass();
        int[] iArr = zs5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (zs5Var.d0.contains(zs5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = zs5Var.h0;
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
    public final void g() {
        int i = this.c;
        zs5 zs5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                zs5Var.D();
                return;
            } else if (i != -3) {
                zs5Var.D();
                zs5Var.P[i].C();
                return;
            } else {
                return;
            }
        }
        zs5Var.b();
        throw new IOException(ny6.m("Unable to bind a sample queue to TrackGroup with MIME type ", zs5Var.c0.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean k() {
        if (this.c != -3) {
            if (d()) {
                int i = this.c;
                zs5 zs5Var = this.b;
                if (zs5Var.B() || !zs5Var.P[i].A(zs5Var.n0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int p(long j) {
        Object next;
        Object obj;
        if (d()) {
            int i = this.c;
            zs5 zs5Var = this.b;
            if (!zs5Var.B()) {
                ys5 ys5Var = zs5Var.P[i];
                int x = ys5Var.x(j, zs5Var.n0);
                ArrayList arrayList = zs5Var.H;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = y40.g(1, arrayList);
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
                zr5 zr5Var = (zr5) obj;
                if (zr5Var != null && !zr5Var.h()) {
                    x = Math.min(x, zr5Var.f(i) - ys5Var.v());
                }
                ys5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }
}
