package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class olb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final ta0 g;

    public olb(ta0 ta0Var, int i) {
        this.g = ta0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        ta0 ta0Var = this.g;
        rzb rzbVar = (rzb) ta0Var.e;
        oob oobVar = (oob) ta0Var.f;
        x84 x84Var = (x84) ta0Var.a;
        uzb y0 = x84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(x84Var.A());
        }
        int k0 = x84Var.k0();
        int L = x84Var.L();
        long k = x84Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, rzbVar);
            k -= dkc.i0(rzbVar.e);
            j = dkc.i0(rzbVar.d);
        } else if (k0 != -1) {
            j = x84Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = x84Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((mob) ta0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((s84) ta0Var.c).a.t1(new j84(2, new qlb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            oobVar.g(3);
            oobVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        oobVar.g(3);
        if (g && j != -9223372036854775807L) {
            oobVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / x84Var.j().a));
        }
        this.e = false;
    }
}
