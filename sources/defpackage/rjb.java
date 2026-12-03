package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class rjb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final na0 h;

    public rjb(na0 na0Var, int i) {
        this.h = na0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        na0 na0Var = this.h;
        smb smbVar = (smb) na0Var.f;
        t84 t84Var = (t84) na0Var.a;
        if (!t84Var.g()) {
            if (this.f) {
                smbVar.g(2);
            }
            this.f = false;
            return;
        }
        wxb y0 = t84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(t84Var.A());
        }
        int k0 = t84Var.k0();
        int L = t84Var.L();
        long k = t84Var.k();
        if (l != null && k0 == -1) {
            k -= gic.i0(y0.g(l, (txb) na0Var.e).e);
        }
        ((qmb) na0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((o84) na0Var.c).a.t1(new f84(2, new ujb(2, i), 1003));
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
        smbVar.g(2);
        smbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
