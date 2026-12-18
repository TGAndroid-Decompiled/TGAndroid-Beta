package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class uvb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final kb0 h;

    public uvb(kb0 kb0Var, int i) {
        this.h = kb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        kb0 kb0Var = this.h;
        fzb fzbVar = (fzb) kb0Var.f;
        vc4 vc4Var = (vc4) kb0Var.a;
        if (!vc4Var.g()) {
            if (this.f) {
                fzbVar.i(2);
            }
            this.f = false;
            return;
        }
        uac y0 = vc4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(vc4Var.A());
        }
        int k0 = vc4Var.k0();
        int L = vc4Var.L();
        long k = vc4Var.k();
        if (l != null && k0 == -1) {
            k -= ovc.n0(y0.g(l, (rac) kb0Var.e).e);
        }
        ((dzb) kb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((pc4) kb0Var.c).a.w1(new dc4(2, new xvb(2, i), 1003));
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
        fzbVar.i(2);
        fzbVar.k(2, i);
    }
}
