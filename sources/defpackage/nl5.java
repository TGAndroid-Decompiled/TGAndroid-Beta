package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class nl5 implements ky9 {
    public final int a;
    public final rl5 b;
    public int c = -1;

    public nl5(rl5 rl5Var, int i) {
        this.b = rl5Var;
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
        rl5 rl5Var = this.b;
        rl5Var.g();
        rl5Var.b0.getClass();
        int[] iArr = rl5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (rl5Var.a0.contains(rl5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = rl5Var.e0;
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
        rl5 rl5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                rl5Var.C();
                return;
            } else if (i != -3) {
                rl5Var.C();
                rl5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        rl5Var.g();
        throw new IOException(en4.x("Unable to bind a sample queue to TrackGroup with MIME type ", rl5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean i() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                rl5 rl5Var = this.b;
                if (rl5Var.z() || !rl5Var.M[i].A(rl5Var.k0)) {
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
            rl5 rl5Var = this.b;
            if (!rl5Var.z()) {
                ql5 ql5Var = rl5Var.M[i];
                int x = ql5Var.x(j, rl5Var.k0);
                ArrayList arrayList = rl5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = a10.g(1, arrayList);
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
                rk5 rk5Var = (rk5) obj;
                if (rk5Var != null && !rk5Var.h()) {
                    x = Math.min(x, rk5Var.g(i) - ql5Var.v());
                }
                ql5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        er4 er4Var;
        if (this.c == -3) {
            sb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            rl5 rl5Var = this.b;
            ArrayList arrayList = rl5Var.E;
            if (!rl5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((rk5) arrayList.get(i4)).w;
                        int length = rl5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (rl5Var.e0[i6] && rl5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    hic.Y(0, i4, arrayList);
                    rk5 rk5Var = (rk5) arrayList.get(0);
                    er4 er4Var2 = rk5Var.d;
                    if (!er4Var2.equals(rl5Var.X)) {
                        rl5Var.w.i(rl5Var.b, er4Var2, rk5Var.e, rk5Var.f, rk5Var.h);
                    }
                    rl5Var.X = er4Var2;
                }
                if (arrayList.isEmpty() || ((rk5) arrayList.get(0)).h()) {
                    int F = rl5Var.M[i2].F(em4Var, sb3Var, i, rl5Var.k0);
                    if (F == -5) {
                        er4 er4Var3 = (er4) em4Var.c;
                        er4Var3.getClass();
                        if (i2 == rl5Var.S) {
                            int b = twe.b(rl5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((rk5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                er4Var = ((rk5) arrayList.get(i3)).d;
                            } else {
                                er4Var = rl5Var.W;
                                er4Var.getClass();
                            }
                            er4Var3 = er4Var3.d(er4Var);
                        }
                        em4Var.c = er4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
