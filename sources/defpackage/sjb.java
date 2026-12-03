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
    public final oa0 h;

    public sjb(oa0 oa0Var, int i) {
        this.h = oa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        oa0 oa0Var = this.h;
        tmb tmbVar = (tmb) oa0Var.f;
        u84 u84Var = (u84) oa0Var.a;
        if (!u84Var.g()) {
            if (this.f) {
                tmbVar.g(2);
            }
            this.f = false;
            return;
        }
        wxb y0 = u84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(u84Var.A());
        }
        int k0 = u84Var.k0();
        int L = u84Var.L();
        long k = u84Var.k();
        if (l != null && k0 == -1) {
            k -= hic.i0(y0.g(l, (txb) oa0Var.e).e);
        }
        ((rmb) oa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((p84) oa0Var.c).a.t1(new g84(2, new vjb(2, i), 1003));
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
