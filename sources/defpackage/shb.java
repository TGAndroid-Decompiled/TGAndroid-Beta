package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class shb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final q90 i;

    public shb(q90 q90Var, int i) {
        this.i = q90Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        q90 q90Var = this.i;
        ukb ukbVar = (ukb) q90Var.f;
        d74 d74Var = (d74) q90Var.a;
        if (d74Var.h() == 2 && d74Var.s() && d74Var.v0() == 0) {
            xvb y0 = d74Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(d74Var.A());
            }
            int k0 = d74Var.k0();
            int L = d74Var.L();
            long b0 = d74Var.b0();
            long max = Math.max(0L, d74Var.o() - Math.max(0L, b0 - d74Var.k()));
            if (l != null && k0 == -1) {
                b0 -= egc.i0(y0.g(l, (uvb) q90Var.e).e);
            }
            ((skb) q90Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((y64) q90Var.c).a.t1(new p64(2, new whb(1, i), 1003));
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
            ukbVar.g(1);
            ukbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            ukbVar.g(1);
        }
        this.g = false;
    }
}
