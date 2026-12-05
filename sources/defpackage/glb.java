package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class glb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final oa0 g;

    public glb(oa0 oa0Var, int i) {
        this.g = oa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        oa0 oa0Var = this.g;
        kzb kzbVar = (kzb) oa0Var.e;
        gob gobVar = (gob) oa0Var.f;
        t84 t84Var = (t84) oa0Var.a;
        nzb y0 = t84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(t84Var.A());
        }
        int k0 = t84Var.k0();
        int L = t84Var.L();
        long k = t84Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, kzbVar);
            k -= wjc.i0(kzbVar.e);
            j = wjc.i0(kzbVar.d);
        } else if (k0 != -1) {
            j = t84Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = t84Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((eob) oa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((o84) oa0Var.c).a.t1(new f84(2, new ilb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            gobVar.g(3);
            gobVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        gobVar.g(3);
        if (g && j != -9223372036854775807L) {
            gobVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / t84Var.i().a));
        }
        this.e = false;
    }
}
