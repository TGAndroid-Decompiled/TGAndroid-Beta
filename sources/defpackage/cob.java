package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class cob {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final za0 h;

    public cob(za0 za0Var, int i) {
        this.h = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        za0 za0Var = this.h;
        erb erbVar = (erb) za0Var.f;
        r94 r94Var = (r94) za0Var.a;
        if (!r94Var.k()) {
            if (this.f) {
                erbVar.g(2);
            }
            this.f = false;
            return;
        }
        l2c y0 = r94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(r94Var.A());
        }
        int k0 = r94Var.k0();
        int L = r94Var.L();
        long n = r94Var.n();
        if (l != null && k0 == -1) {
            n -= smc.i0(y0.g(l, (i2c) za0Var.e).e);
        }
        ((crb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && n == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((m94) za0Var.c).a.t1(new d94(2, new fob(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        this.e = n;
        erbVar.g(2);
        erbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
