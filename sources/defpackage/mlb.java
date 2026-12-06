package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class mlb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final ta0 i;

    public mlb(ta0 ta0Var, int i) {
        this.i = ta0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        ta0 ta0Var = this.i;
        oob oobVar = (oob) ta0Var.f;
        x84 x84Var = (x84) ta0Var.a;
        if (x84Var.h() == 2 && x84Var.s() && x84Var.v0() == 0) {
            uzb y0 = x84Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(x84Var.A());
            }
            int k0 = x84Var.k0();
            int L = x84Var.L();
            long b0 = x84Var.b0();
            long max = Math.max(0L, x84Var.o() - Math.max(0L, b0 - x84Var.k()));
            if (l != null && k0 == -1) {
                b0 -= dkc.i0(y0.g(l, (rzb) ta0Var.e).e);
            }
            ((mob) ta0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((s84) ta0Var.c).a.t1(new j84(2, new qlb(1, i), 1003));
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
            oobVar.g(1);
            oobVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            oobVar.g(1);
        }
        this.g = false;
    }
}
