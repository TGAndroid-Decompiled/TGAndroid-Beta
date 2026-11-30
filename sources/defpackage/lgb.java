package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class lgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final q90 i;

    public lgb(q90 q90Var, int i) {
        this.i = q90Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        q90 q90Var = this.i;
        njb njbVar = (njb) q90Var.f;
        b74 b74Var = (b74) q90Var.a;
        if (b74Var.h() == 2 && b74Var.s() && b74Var.v0() == 0) {
            qub y0 = b74Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(b74Var.A());
            }
            int k0 = b74Var.k0();
            int L = b74Var.L();
            long b0 = b74Var.b0();
            long max = Math.max(0L, b74Var.o() - Math.max(0L, b0 - b74Var.k()));
            if (l != null && k0 == -1) {
                b0 -= xec.i0(y0.g(l, (nub) q90Var.e).e);
            }
            ((ljb) q90Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((w64) q90Var.c).a.t1(new n64(2, new pgb(1, i), 1003));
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
            njbVar.g(1);
            njbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            njbVar.g(1);
        }
        this.g = false;
    }
}
