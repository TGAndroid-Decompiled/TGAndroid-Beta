package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class nxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final ic0 i;

    public nxb(ic0 ic0Var, int i) {
        this.i = ic0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        ic0 ic0Var = this.i;
        a1c a1cVar = (a1c) ic0Var.f;
        td4 td4Var = (td4) ic0Var.a;
        if (td4Var.h() == 2 && td4Var.s() && td4Var.v0() == 0) {
            awd y0 = td4Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(td4Var.A());
            }
            int k0 = td4Var.k0();
            int L = td4Var.L();
            long b0 = td4Var.b0();
            long max = Math.max(0L, td4Var.o() - Math.max(0L, b0 - td4Var.j()));
            if (l != null && k0 == -1) {
                b0 -= ghe.n0(y0.g(l, (xvd) ic0Var.e).e);
            }
            ((y0c) ic0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((nd4) ic0Var.c).a.w1(new cd4(2, new rxb(1, i), 1003));
                        return;
                    }
                    return;
                }
            } else {
                obj = l;
            }
            this.g = true;
            this.h = elapsedRealtime;
            this.b = obj;
            this.c = k0;
            this.d = L;
            this.e = b0;
            this.f = max;
            a1cVar.i(1);
            a1cVar.k(1, i);
            return;
        }
        if (this.g) {
            a1cVar.i(1);
        }
        this.g = false;
    }
}
