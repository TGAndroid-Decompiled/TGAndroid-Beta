package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class thb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final q90 h;

    public thb(q90 q90Var, int i) {
        this.h = q90Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        q90 q90Var = this.h;
        ukb ukbVar = (ukb) q90Var.f;
        d74 d74Var = (d74) q90Var.a;
        if (!d74Var.i()) {
            if (this.f) {
                ukbVar.g(2);
            }
            this.f = false;
            return;
        }
        xvb y0 = d74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(d74Var.A());
        }
        int k0 = d74Var.k0();
        int L = d74Var.L();
        long k = d74Var.k();
        if (l != null && k0 == -1) {
            k -= egc.i0(y0.g(l, (uvb) q90Var.e).e);
        }
        ((skb) q90Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((y64) q90Var.c).a.t1(new p64(2, new whb(2, i), 1003));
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
        ukbVar.g(2);
        ukbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
