package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class nlb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final ta0 h;

    public nlb(ta0 ta0Var, int i) {
        this.h = ta0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        ta0 ta0Var = this.h;
        oob oobVar = (oob) ta0Var.f;
        x84 x84Var = (x84) ta0Var.a;
        if (!x84Var.g()) {
            if (this.f) {
                oobVar.g(2);
            }
            this.f = false;
            return;
        }
        uzb y0 = x84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(x84Var.A());
        }
        int k0 = x84Var.k0();
        int L = x84Var.L();
        long k = x84Var.k();
        if (l != null && k0 == -1) {
            k -= dkc.i0(y0.g(l, (rzb) ta0Var.e).e);
        }
        ((mob) ta0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((s84) ta0Var.c).a.t1(new j84(2, new qlb(2, i), 1003));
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
        oobVar.g(2);
        oobVar.a.sendEmptyMessageDelayed(2, i);
    }
}
