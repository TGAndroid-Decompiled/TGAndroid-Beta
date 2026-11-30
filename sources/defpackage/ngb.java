package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class ngb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final q90 g;

    public ngb(q90 q90Var, int i) {
        this.g = q90Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        q90 q90Var = this.g;
        nub nubVar = (nub) q90Var.e;
        njb njbVar = (njb) q90Var.f;
        b74 b74Var = (b74) q90Var.a;
        qub y0 = b74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(b74Var.A());
        }
        int k0 = b74Var.k0();
        int L = b74Var.L();
        long k = b74Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, nubVar);
            k -= xec.i0(nubVar.e);
            j = xec.i0(nubVar.d);
        } else if (k0 != -1) {
            j = b74Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean i = b74Var.i();
        if (i && j != -9223372036854775807L && k >= j) {
            ((ljb) q90Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i2 = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i2) {
                    ((w64) q90Var.c).a.t1(new n64(2, new pgb(3, i2), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            njbVar.g(3);
            njbVar.a.sendEmptyMessageDelayed(3, i2);
            return;
        }
        njbVar.g(3);
        if (i && j != -9223372036854775807L) {
            njbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / b74Var.f().a));
        }
        this.e = false;
    }
}
