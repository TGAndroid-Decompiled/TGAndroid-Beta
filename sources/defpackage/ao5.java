package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class ao5 implements x1a {
    public final int a;
    public final eo5 b;
    public int c = -1;

    public ao5(eo5 eo5Var, int i) {
        this.b = eo5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final void b() {
        int i = this.c;
        eo5 eo5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                eo5Var.F();
                return;
            } else if (i != -3) {
                eo5Var.F();
                eo5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        eo5Var.b();
        throw new IOException(io4.x("Unable to bind a sample queue to TrackGroup with MIME type ", eo5Var.Z.a(this.a).d[0].t, "."));
    }

    public final void c() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        eo5 eo5Var = this.b;
        eo5Var.b();
        eo5Var.b0.getClass();
        int[] iArr = eo5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (eo5Var.a0.contains(eo5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = eo5Var.e0;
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
                eo5 eo5Var = this.b;
                if (eo5Var.D() || !eo5Var.M[i].A(eo5Var.k0)) {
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
            eo5 eo5Var = this.b;
            if (!eo5Var.D()) {
                do5 do5Var = eo5Var.M[i];
                int x = do5Var.x(j, eo5Var.k0);
                ArrayList arrayList = eo5Var.E;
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
                en5 en5Var = (en5) obj;
                if (en5Var != null && !en5Var.h()) {
                    x = Math.min(x, en5Var.g(i) - do5Var.v());
                }
                do5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        hs4 hs4Var;
        if (this.c == -3) {
            nc3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            eo5 eo5Var = this.b;
            ArrayList arrayList = eo5Var.E;
            if (!eo5Var.D()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((en5) arrayList.get(i4)).w;
                        int length = eo5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (eo5Var.e0[i6] && eo5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    nmc.Y(0, i4, arrayList);
                    en5 en5Var = (en5) arrayList.get(0);
                    hs4 hs4Var2 = en5Var.d;
                    if (!hs4Var2.equals(eo5Var.X)) {
                        eo5Var.w.i(eo5Var.b, hs4Var2, en5Var.e, en5Var.f, en5Var.h);
                    }
                    eo5Var.X = hs4Var2;
                }
                if (arrayList.isEmpty() || ((en5) arrayList.get(0)).h()) {
                    int F = eo5Var.M[i2].F(qq4Var, nc3Var, i, eo5Var.k0);
                    if (F == -5) {
                        hs4 hs4Var3 = (hs4) qq4Var.c;
                        hs4Var3.getClass();
                        if (i2 == eo5Var.S) {
                            int b = f1f.b(eo5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((en5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                hs4Var = ((en5) arrayList.get(i3)).d;
                            } else {
                                hs4Var = eo5Var.W;
                                hs4Var.getClass();
                            }
                            hs4Var3 = hs4Var3.d(hs4Var);
                        }
                        qq4Var.c = hs4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
