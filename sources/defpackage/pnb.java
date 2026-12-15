package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class pnb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final za0 i;

    public pnb(za0 za0Var, int i) {
        this.i = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        za0 za0Var = this.i;
        rqb rqbVar = (rqb) za0Var.f;
        o94 o94Var = (o94) za0Var.a;
        if (o94Var.h() == 2 && o94Var.s() && o94Var.v0() == 0) {
            a2c y0 = o94Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(o94Var.A());
            }
            int k0 = o94Var.k0();
            int L = o94Var.L();
            long b0 = o94Var.b0();
            long max = Math.max(0L, o94Var.o() - Math.max(0L, b0 - o94Var.n()));
            if (l != null && k0 == -1) {
                b0 -= gmc.i0(y0.g(l, (x1c) za0Var.e).e);
            }
            ((pqb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((j94) za0Var.c).a.t1(new a94(2, new tnb(1, i), 1003));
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
            rqbVar.g(1);
            rqbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            rqbVar.g(1);
        }
        this.g = false;
    }
}
