package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class cu5 implements cba {
    public final int a;
    public final gu5 b;
    public int c = -1;

    public cu5(gu5 gu5Var, int i) {
        this.b = gu5Var;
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
        alf.f(z);
        gu5 gu5Var = this.b;
        gu5Var.g();
        gu5Var.e0.getClass();
        int[] iArr = gu5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (gu5Var.d0.contains(gu5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = gu5Var.h0;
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
        gu5 gu5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                gu5Var.D();
                return;
            } else if (i != -3) {
                gu5Var.D();
                gu5Var.P[i].C();
                return;
            } else {
                return;
            }
        }
        gu5Var.g();
        throw new IOException(yz6.m("Unable to bind a sample queue to TrackGroup with MIME type ", gu5Var.c0.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                gu5 gu5Var = this.b;
                if (gu5Var.B() || !gu5Var.P[i].A(gu5Var.n0)) {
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
        if (c()) {
            int i = this.c;
            gu5 gu5Var = this.b;
            if (!gu5Var.B()) {
                fu5 fu5Var = gu5Var.P[i];
                int x = fu5Var.x(j, gu5Var.n0);
                ArrayList arrayList = gu5Var.H;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = y50.g(1, arrayList);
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
                gt5 gt5Var = (gt5) obj;
                if (gt5Var != null && !gt5Var.g()) {
                    x = Math.min(x, gt5Var.f(i) - fu5Var.v());
                }
                fu5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        ix4 ix4Var;
        if (this.c == -3) {
            bf3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            gu5 gu5Var = this.b;
            ArrayList arrayList = gu5Var.H;
            if (!gu5Var.B()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((gt5) arrayList.get(i4)).w;
                        int length = gu5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (gu5Var.h0[i6] && gu5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    ayc.d0(0, i4, arrayList);
                    gt5 gt5Var = (gt5) arrayList.get(0);
                    ix4 ix4Var2 = gt5Var.d;
                    if (!ix4Var2.equals(gu5Var.a0)) {
                        gu5Var.w.j(gu5Var.b, ix4Var2, gt5Var.e, gt5Var.f, gt5Var.h);
                    }
                    gu5Var.a0 = ix4Var2;
                }
                if (arrayList.isEmpty() || ((gt5) arrayList.get(0)).g()) {
                    int F = gu5Var.P[i2].F(aj4Var, bf3Var, i, gu5Var.n0);
                    if (F == -5) {
                        ix4 ix4Var3 = (ix4) aj4Var.c;
                        ix4Var3.getClass();
                        if (i2 == gu5Var.V) {
                            int b = oef.b(gu5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((gt5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                ix4Var = ((gt5) arrayList.get(i3)).d;
                            } else {
                                ix4Var = gu5Var.Z;
                                ix4Var.getClass();
                            }
                            ix4Var3 = ix4Var3.e(ix4Var);
                        }
                        aj4Var.c = ix4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
