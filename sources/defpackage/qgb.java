package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class qgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final nb0 i;

    public qgb(nb0 nb0Var, int i) {
        this.i = nb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        nb0 nb0Var = this.i;
        zjb zjbVar = (zjb) nb0Var.f;
        e84 e84Var = (e84) nb0Var.a;
        if (e84Var.h() == 2 && e84Var.s() && e84Var.v0() == 0) {
            zye y0 = e84Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(e84Var.A());
            }
            int k0 = e84Var.k0();
            int L = e84Var.L();
            long b0 = e84Var.b0();
            long max = Math.max(0L, e84Var.o() - Math.max(0L, b0 - e84Var.k()));
            if (l != null && k0 == -1) {
                b0 -= pjf.n0(y0.g(l, (wye) nb0Var.e).e);
            }
            ((xjb) nb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((y74) nb0Var.c).a.w1(new n74(2, new tgb(1, i), 1003));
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
            zjbVar.i(1);
            zjbVar.k(1, i);
            return;
        }
        if (this.g) {
            zjbVar.i(1);
        }
        this.g = false;
    }
}
