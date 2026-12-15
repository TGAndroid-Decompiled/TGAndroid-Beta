package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class bob {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final za0 g;

    public bob(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        za0 za0Var = this.g;
        g2c g2cVar = (g2c) za0Var.e;
        crb crbVar = (crb) za0Var.f;
        r94 r94Var = (r94) za0Var.a;
        j2c y0 = r94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(r94Var.A());
        }
        int k0 = r94Var.k0();
        int L = r94Var.L();
        long n = r94Var.n();
        if (l != null && k0 == -1) {
            y0.g(l, g2cVar);
            n -= pmc.i0(g2cVar.e);
            j = pmc.i0(g2cVar.d);
        } else if (k0 != -1) {
            j = r94Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean k = r94Var.k();
        if (k && j != -9223372036854775807L && n >= j) {
            ((arb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((m94) za0Var.c).a.t1(new d94(2, new dob(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            crbVar.g(3);
            crbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        crbVar.g(3);
        if (k && j != -9223372036854775807L) {
            crbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - n)) / r94Var.e().a));
        }
        this.e = false;
    }
}
