package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class cl5 implements ax9 {
    public final int a;
    public final gl5 b;
    public int c = -1;

    public cl5(gl5 gl5Var, int i) {
        this.b = gl5Var;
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
        a7i.f(z);
        gl5 gl5Var = this.b;
        gl5Var.c();
        gl5Var.e0.getClass();
        int[] iArr = gl5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (gl5Var.d0.contains(gl5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = gl5Var.h0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    @Override
    public final void c() {
        int i = this.c;
        gl5 gl5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                gl5Var.D();
                return;
            } else if (i != -3) {
                gl5Var.D();
                gl5Var.P[i].C();
                return;
            } else {
                return;
            }
        }
        gl5Var.c();
        throw new IOException(zo6.o("Unable to bind a sample queue to TrackGroup with MIME type ", gl5Var.c0.a(this.a).d[0].t, "."));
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
                gl5 gl5Var = this.b;
                if (gl5Var.B() || !gl5Var.P[i].A(gl5Var.n0)) {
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
            gl5 gl5Var = this.b;
            if (!gl5Var.B()) {
                fl5 fl5Var = gl5Var.P[i];
                int x = fl5Var.x(j, gl5Var.n0);
                ArrayList arrayList = gl5Var.H;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = c50.g(1, arrayList);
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
                gk5 gk5Var = (gk5) obj;
                if (gk5Var != null && !gk5Var.h()) {
                    x = Math.min(x, gk5Var.g(i) - fl5Var.v());
                }
                fl5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        qq4 qq4Var;
        if (this.c == -3) {
            ia3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            gl5 gl5Var = this.b;
            ArrayList arrayList = gl5Var.H;
            if (!gl5Var.B()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((gk5) arrayList.get(i4)).w;
                        int length = gl5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (gl5Var.h0[i6] && gl5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    pjf.d0(0, i4, arrayList);
                    gk5 gk5Var = (gk5) arrayList.get(0);
                    qq4 qq4Var2 = gk5Var.d;
                    if (!qq4Var2.equals(gl5Var.a0)) {
                        gl5Var.w.j(gl5Var.b, qq4Var2, gk5Var.e, gk5Var.f, gk5Var.h);
                    }
                    gl5Var.a0 = qq4Var2;
                }
                if (arrayList.isEmpty() || ((gk5) arrayList.get(0)).h()) {
                    int F = gl5Var.P[i2].F(oj3Var, ia3Var, i, gl5Var.n0);
                    if (F == -5) {
                        qq4 qq4Var3 = (qq4) oj3Var.c;
                        qq4Var3.getClass();
                        if (i2 == gl5Var.V) {
                            int b = h1i.b(gl5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((gk5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                qq4Var = ((gk5) arrayList.get(i3)).d;
                            } else {
                                qq4Var = gl5Var.Z;
                                qq4Var.getClass();
                            }
                            qq4Var3 = qq4Var3.e(qq4Var);
                        }
                        oj3Var.c = qq4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
