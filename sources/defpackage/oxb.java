package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class oxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final ic0 h;

    public oxb(ic0 ic0Var, int i) {
        this.h = ic0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        ic0 ic0Var = this.h;
        a1c a1cVar = (a1c) ic0Var.f;
        td4 td4Var = (td4) ic0Var.a;
        if (!td4Var.g()) {
            if (this.f) {
                a1cVar.i(2);
            }
            this.f = false;
            return;
        }
        awd y0 = td4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(td4Var.A());
        }
        int k0 = td4Var.k0();
        int L = td4Var.L();
        long j = td4Var.j();
        if (l != null && k0 == -1) {
            j -= ghe.n0(y0.g(l, (xvd) ic0Var.e).e);
        }
        ((y0c) ic0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && j == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((nd4) ic0Var.c).a.w1(new cd4(2, new rxb(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        this.e = j;
        a1cVar.i(2);
        a1cVar.k(2, i);
    }
}
