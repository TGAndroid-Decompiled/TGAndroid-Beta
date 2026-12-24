package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class uxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final kc0 i;

    public uxb(kc0 kc0Var, int i) {
        this.i = kc0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        kc0 kc0Var = this.i;
        h1c h1cVar = (h1c) kc0Var.f;
        ae4 ae4Var = (ae4) kc0Var.a;
        if (ae4Var.h() == 2 && ae4Var.s() && ae4Var.v0() == 0) {
            wcc y0 = ae4Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(ae4Var.A());
            }
            int k0 = ae4Var.k0();
            int L = ae4Var.L();
            long b0 = ae4Var.b0();
            long max = Math.max(0L, ae4Var.o() - Math.max(0L, b0 - ae4Var.k()));
            if (l != null && k0 == -1) {
                b0 -= ayc.n0(y0.g(l, (tcc) kc0Var.e).e);
            }
            ((f1c) kc0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((ud4) kc0Var.c).a.w1(new jd4(2, new yxb(1, i), 1003));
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
            h1cVar.i(1);
            h1cVar.k(1, i);
            return;
        }
        if (this.g) {
            h1cVar.i(1);
        }
        this.g = false;
    }
}
