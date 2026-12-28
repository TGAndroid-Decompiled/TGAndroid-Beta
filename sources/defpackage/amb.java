package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class amb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final sb0 h;

    public amb(sb0 sb0Var, int i) {
        this.h = sb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        sb0 sb0Var = this.h;
        cpb cpbVar = (cpb) sb0Var.f;
        ea4 ea4Var = (ea4) sb0Var.a;
        if (!ea4Var.g()) {
            if (this.f) {
                cpbVar.i(2);
            }
            this.f = false;
            return;
        }
        cne y0 = ea4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(ea4Var.A());
        }
        int k0 = ea4Var.k0();
        int L = ea4Var.L();
        long k = ea4Var.k();
        if (l != null && k0 == -1) {
            k -= t7f.n0(y0.g(l, (zme) sb0Var.e).e);
        }
        ((apb) sb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((y94) sb0Var.c).a.w1(new n94(2, new dmb(2, i), 1003));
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
        cpbVar.i(2);
        cpbVar.k(2, i);
    }
}
