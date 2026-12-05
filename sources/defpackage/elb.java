package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class elb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final oa0 i;

    public elb(oa0 oa0Var, int i) {
        this.i = oa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        oa0 oa0Var = this.i;
        gob gobVar = (gob) oa0Var.f;
        t84 t84Var = (t84) oa0Var.a;
        if (t84Var.h() == 2 && t84Var.s() && t84Var.v0() == 0) {
            nzb y0 = t84Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(t84Var.A());
            }
            int k0 = t84Var.k0();
            int L = t84Var.L();
            long b0 = t84Var.b0();
            long max = Math.max(0L, t84Var.o() - Math.max(0L, b0 - t84Var.k()));
            if (l != null && k0 == -1) {
                b0 -= wjc.i0(y0.g(l, (kzb) oa0Var.e).e);
            }
            ((eob) oa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((o84) oa0Var.c).a.t1(new f84(2, new ilb(1, i), 1003));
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
            gobVar.g(1);
            gobVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            gobVar.g(1);
        }
        this.g = false;
    }
}
