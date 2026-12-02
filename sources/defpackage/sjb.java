package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class sjb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final na0 h;

    public sjb(na0 na0Var, int i) {
        this.h = na0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        na0 na0Var = this.h;
        tmb tmbVar = (tmb) na0Var.f;
        t84 t84Var = (t84) na0Var.a;
        if (!t84Var.g()) {
            if (this.f) {
                tmbVar.g(2);
            }
            this.f = false;
            return;
        }
        xxb y0 = t84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(t84Var.A());
        }
        int k0 = t84Var.k0();
        int L = t84Var.L();
        long k = t84Var.k();
        if (l != null && k0 == -1) {
            k -= hic.i0(y0.g(l, (uxb) na0Var.e).e);
        }
        ((rmb) na0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((o84) na0Var.c).a.t1(new f84(2, new vjb(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        this.e = k;
        tmbVar.g(2);
        tmbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
