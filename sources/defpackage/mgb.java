package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class mgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final q90 h;

    public mgb(q90 q90Var, int i) {
        this.h = q90Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        q90 q90Var = this.h;
        njb njbVar = (njb) q90Var.f;
        b74 b74Var = (b74) q90Var.a;
        if (!b74Var.i()) {
            if (this.f) {
                njbVar.g(2);
            }
            this.f = false;
            return;
        }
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
            k -= xec.i0(y0.g(l, (nub) q90Var.e).e);
        }
        ((ljb) q90Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((w64) q90Var.c).a.t1(new n64(2, new pgb(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        this.e = k;
        njbVar.g(2);
        njbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
