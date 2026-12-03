package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class tjb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final oa0 g;

    public tjb(oa0 oa0Var, int i) {
        this.g = oa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        oa0 oa0Var = this.g;
        txb txbVar = (txb) oa0Var.e;
        tmb tmbVar = (tmb) oa0Var.f;
        u84 u84Var = (u84) oa0Var.a;
        wxb y0 = u84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(u84Var.A());
        }
        int k0 = u84Var.k0();
        int L = u84Var.L();
        long k = u84Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, txbVar);
            k -= hic.i0(txbVar.e);
            j = hic.i0(txbVar.d);
        } else if (k0 != -1) {
            j = u84Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = u84Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((rmb) oa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((p84) oa0Var.c).a.t1(new g84(2, new vjb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            tmbVar.g(3);
            tmbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        tmbVar.g(3);
        if (g && j != -9223372036854775807L) {
            tmbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / u84Var.i().a));
        }
        this.e = false;
    }
}
