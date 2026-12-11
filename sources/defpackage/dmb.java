package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class dmb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final ya0 i;

    public dmb(ya0 ya0Var, int i) {
        this.i = ya0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        ya0 ya0Var = this.i;
        gpb gpbVar = (gpb) ya0Var.f;
        a94 a94Var = (a94) ya0Var.a;
        if (a94Var.h() == 2 && a94Var.s() && a94Var.v0() == 0) {
            j0c y0 = a94Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(a94Var.A());
            }
            int k0 = a94Var.k0();
            int L = a94Var.L();
            long b0 = a94Var.b0();
            long max = Math.max(0L, a94Var.o() - Math.max(0L, b0 - a94Var.k()));
            if (l != null && k0 == -1) {
                b0 -= nkc.i0(y0.g(l, (g0c) ya0Var.e).e);
            }
            ((epb) ya0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((v84) ya0Var.c).a.t1(new m84(2, new hmb(1, i), 1003));
                        return;
                    }
                    return;
                }
            } else {
                obj = l;
            }
            this.g = true;
            this.h = elapsedRealtime;
            this.b = obj;
            this.c = k0;
            this.d = L;
            this.e = b0;
            this.f = max;
            gpbVar.g(1);
            gpbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            gpbVar.g(1);
        }
        this.g = false;
    }
}
