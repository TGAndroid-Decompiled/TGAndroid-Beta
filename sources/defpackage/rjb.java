package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class rjb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final oa0 i;

    public rjb(oa0 oa0Var, int i) {
        this.i = oa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        oa0 oa0Var = this.i;
        tmb tmbVar = (tmb) oa0Var.f;
        u84 u84Var = (u84) oa0Var.a;
        if (u84Var.h() == 2 && u84Var.s() && u84Var.v0() == 0) {
            wxb y0 = u84Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(u84Var.A());
            }
            int k0 = u84Var.k0();
            int L = u84Var.L();
            long b0 = u84Var.b0();
            long max = Math.max(0L, u84Var.o() - Math.max(0L, b0 - u84Var.k()));
            if (l != null && k0 == -1) {
                b0 -= hic.i0(y0.g(l, (txb) oa0Var.e).e);
            }
            ((rmb) oa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((p84) oa0Var.c).a.t1(new g84(2, new vjb(1, i), 1003));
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
            tmbVar.g(1);
            tmbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            tmbVar.g(1);
        }
        this.g = false;
    }
}
