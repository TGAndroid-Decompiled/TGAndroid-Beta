package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class fmb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final ya0 g;

    public fmb(ya0 ya0Var, int i) {
        this.g = ya0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        ya0 ya0Var = this.g;
        g0c g0cVar = (g0c) ya0Var.e;
        gpb gpbVar = (gpb) ya0Var.f;
        a94 a94Var = (a94) ya0Var.a;
        j0c y0 = a94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(a94Var.A());
        }
        int k0 = a94Var.k0();
        int L = a94Var.L();
        long k = a94Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, g0cVar);
            k -= nkc.i0(g0cVar.e);
            j = nkc.i0(g0cVar.d);
        } else if (k0 != -1) {
            j = a94Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean f = a94Var.f();
        if (f && j != -9223372036854775807L && k >= j) {
            ((epb) ya0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((v84) ya0Var.c).a.t1(new m84(2, new hmb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            gpbVar.g(3);
            gpbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        gpbVar.g(3);
        if (f && j != -9223372036854775807L) {
            gpbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / a94Var.j().a));
        }
        this.e = false;
    }
}
