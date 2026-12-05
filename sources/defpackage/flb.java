package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class flb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final oa0 h;

    public flb(oa0 oa0Var, int i) {
        this.h = oa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        oa0 oa0Var = this.h;
        gob gobVar = (gob) oa0Var.f;
        t84 t84Var = (t84) oa0Var.a;
        if (!t84Var.g()) {
            if (this.f) {
                gobVar.g(2);
            }
            this.f = false;
            return;
        }
        nzb y0 = t84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(t84Var.A());
        }
        int k0 = t84Var.k0();
        int L = t84Var.L();
        long k = t84Var.k();
        if (l != null && k0 == -1) {
            k -= wjc.i0(y0.g(l, (kzb) oa0Var.e).e);
        }
        ((eob) oa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((o84) oa0Var.c).a.t1(new f84(2, new ilb(2, i), 1003));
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
        gobVar.g(2);
        gobVar.a.sendEmptyMessageDelayed(2, i);
    }
}
