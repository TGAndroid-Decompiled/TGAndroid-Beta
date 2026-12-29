package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class aob {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final sb0 h;

    public aob(sb0 sb0Var, int i) {
        this.h = sb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        sb0 sb0Var = this.h;
        krb krbVar = (krb) sb0Var.f;
        fa4 fa4Var = (fa4) sb0Var.a;
        if (!fa4Var.g()) {
            if (this.f) {
                krbVar.i(2);
            }
            this.f = false;
            return;
        }
        dqe y0 = fa4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(fa4Var.A());
        }
        int k0 = fa4Var.k0();
        int L = fa4Var.L();
        long k = fa4Var.k();
        if (l != null && k0 == -1) {
            k -= lbf.n0(y0.g(l, (aqe) sb0Var.e).e);
        }
        ((irb) sb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((z94) sb0Var.c).a.w1(new o94(2, new dob(2, i), 1003));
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
        krbVar.i(2);
        krbVar.k(2, i);
    }
}
