package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class emb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final ya0 h;

    public emb(ya0 ya0Var, int i) {
        this.h = ya0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        ya0 ya0Var = this.h;
        gpb gpbVar = (gpb) ya0Var.f;
        a94 a94Var = (a94) ya0Var.a;
        if (!a94Var.f()) {
            if (this.f) {
                gpbVar.g(2);
            }
            this.f = false;
            return;
        }
        j0c y0 = a94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(a94Var.A());
        }
        int k0 = a94Var.k0();
        int L = a94Var.L();
        long k = a94Var.k();
        if (l != null && k0 == -1) {
            k -= nkc.i0(y0.g(l, (g0c) ya0Var.e).e);
        }
        ((epb) ya0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((v84) ya0Var.c).a.t1(new m84(2, new hmb(2, i), 1003));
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
        gpbVar.g(2);
        gpbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
