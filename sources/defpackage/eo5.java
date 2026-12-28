package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class eo5 implements f1a {
    public final int a;
    public final io5 b;
    public int c = -1;

    public eo5(io5 io5Var, int i) {
        this.b = io5Var;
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
        evh.f(z);
        io5 io5Var = this.b;
        io5Var.d();
        io5Var.e0.getClass();
        int[] iArr = io5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (io5Var.d0.contains(io5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = io5Var.h0;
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
    public final boolean d() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                io5 io5Var = this.b;
                if (io5Var.A() || !io5Var.P[i].A(io5Var.n0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void e() {
        int i = this.c;
        io5 io5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                io5Var.C();
                return;
            } else if (i != -3) {
                io5Var.C();
                io5Var.P[i].C();
                return;
            } else {
                return;
            }
        }
        io5Var.d();
        throw new IOException(ss6.o("Unable to bind a sample queue to TrackGroup with MIME type ", io5Var.c0.a(this.a).d[0].t, "."));
    }

    @Override
    public final int o(long j) {
        Object next;
        Object obj;
        if (c()) {
            int i = this.c;
            io5 io5Var = this.b;
            if (!io5Var.A()) {
                ho5 ho5Var = io5Var.P[i];
                int x = ho5Var.x(j, io5Var.n0);
                ArrayList arrayList = io5Var.H;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = h50.g(1, arrayList);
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
                in5 in5Var = (in5) obj;
                if (in5Var != null && !in5Var.h()) {
                    x = Math.min(x, in5Var.g(i) - ho5Var.v());
                }
                ho5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        dt4 dt4Var;
        if (this.c == -3) {
            wb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            io5 io5Var = this.b;
            ArrayList arrayList = io5Var.H;
            if (!io5Var.A()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((in5) arrayList.get(i4)).w;
                        int length = io5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (io5Var.h0[i6] && io5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    t7f.d0(0, i4, arrayList);
                    in5 in5Var = (in5) arrayList.get(0);
                    dt4 dt4Var2 = in5Var.d;
                    if (!dt4Var2.equals(io5Var.a0)) {
                        io5Var.w.i(io5Var.b, dt4Var2, in5Var.e, in5Var.f, in5Var.h);
                    }
                    io5Var.a0 = dt4Var2;
                }
                if (arrayList.isEmpty() || ((in5) arrayList.get(0)).h()) {
                    int F = io5Var.P[i2].F(dy3Var, wb3Var, i, io5Var.n0);
                    if (F == -5) {
                        dt4 dt4Var3 = (dt4) dy3Var.c;
                        dt4Var3.getClass();
                        if (i2 == io5Var.V) {
                            int b = eph.b(io5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((in5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                dt4Var = ((in5) arrayList.get(i3)).d;
                            } else {
                                dt4Var = io5Var.Z;
                                dt4Var.getClass();
                            }
                            dt4Var3 = dt4Var3.e(dt4Var);
                        }
                        dy3Var.c = dt4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
