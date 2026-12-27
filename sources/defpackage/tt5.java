package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class tt5 implements uaa {
    public final int a;
    public final xt5 b;
    public int c = -1;

    public tt5(xt5 xt5Var, int i) {
        this.b = xt5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final void b() {
        int i = this.c;
        xt5 xt5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                xt5Var.C();
                return;
            } else if (i != -3) {
                xt5Var.C();
                xt5Var.P[i].C();
                return;
            } else {
                return;
            }
        }
        xt5Var.b();
        throw new IOException(qz6.n("Unable to bind a sample queue to TrackGroup with MIME type ", xt5Var.c0.a(this.a).d[0].t, "."));
    }

    public final void c() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        xt5 xt5Var = this.b;
        xt5Var.b();
        xt5Var.e0.getClass();
        int[] iArr = xt5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (xt5Var.d0.contains(xt5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = xt5Var.h0;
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
                xt5 xt5Var = this.b;
                if (xt5Var.A() || !xt5Var.P[i].A(xt5Var.n0)) {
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
        if (d()) {
            int i = this.c;
            xt5 xt5Var = this.b;
            if (!xt5Var.A()) {
                wt5 wt5Var = xt5Var.P[i];
                int x = wt5Var.x(j, xt5Var.n0);
                ArrayList arrayList = xt5Var.H;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = w50.g(1, arrayList);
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
                xs5 xs5Var = (xs5) obj;
                if (xs5Var != null && !xs5Var.g()) {
                    x = Math.min(x, xs5Var.f(i) - wt5Var.v());
                }
                wt5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        cx4 cx4Var;
        if (this.c == -3) {
            te3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            xt5 xt5Var = this.b;
            ArrayList arrayList = xt5Var.H;
            if (!xt5Var.A()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((xs5) arrayList.get(i4)).w;
                        int length = xt5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (xt5Var.h0[i6] && xt5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    ghe.d0(0, i4, arrayList);
                    xs5 xs5Var = (xs5) arrayList.get(0);
                    cx4 cx4Var2 = xs5Var.d;
                    if (!cx4Var2.equals(xt5Var.a0)) {
                        xt5Var.w.j(xt5Var.b, cx4Var2, xs5Var.e, xs5Var.f, xs5Var.h);
                    }
                    xt5Var.a0 = cx4Var2;
                }
                if (arrayList.isEmpty() || ((xs5) arrayList.get(0)).g()) {
                    int F = xt5Var.P[i2].F(ti4Var, te3Var, i, xt5Var.n0);
                    if (F == -5) {
                        cx4 cx4Var3 = (cx4) ti4Var.c;
                        cx4Var3.getClass();
                        if (i2 == xt5Var.V) {
                            int b = wxg.b(xt5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((xs5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                cx4Var = ((xs5) arrayList.get(i3)).d;
                            } else {
                                cx4Var = xt5Var.Z;
                                cx4Var.getClass();
                            }
                            cx4Var3 = cx4Var3.e(cx4Var);
                        }
                        ti4Var.c = cx4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
