package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class jmb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final ya0 h;

    public jmb(ya0 ya0Var, int i) {
        this.h = ya0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        ya0 ya0Var = this.h;
        kpb kpbVar = (kpb) ya0Var.f;
        b94 b94Var = (b94) ya0Var.a;
        if (!b94Var.g()) {
            if (this.f) {
                kpbVar.g(2);
            }
            this.f = false;
            return;
        }
        o0c y0 = b94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(b94Var.A());
        }
        int k0 = b94Var.k0();
        int L = b94Var.L();
        long k = b94Var.k();
        if (l != null && k0 == -1) {
            k -= wkc.i0(y0.g(l, (l0c) ya0Var.e).e);
        }
        ((ipb) ya0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((w84) ya0Var.c).a.t1(new n84(2, new mmb(2, i), 1003));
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
        kpbVar.g(2);
        kpbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
