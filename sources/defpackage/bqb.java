package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class bqb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final za0 h;

    public bqb(za0 za0Var, int i) {
        this.h = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        za0 za0Var = this.h;
        ktb ktbVar = (ktb) za0Var.f;
        o94 o94Var = (o94) za0Var.a;
        if (!o94Var.i()) {
            if (this.f) {
                ktbVar.g(2);
            }
            this.f = false;
            return;
        }
        y4c y0 = o94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(o94Var.A());
        }
        int k0 = o94Var.k0();
        int L = o94Var.L();
        long k = o94Var.k();
        if (l != null && k0 == -1) {
            k -= spc.i0(y0.g(l, (v4c) za0Var.e).e);
        }
        ((itb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((j94) za0Var.c).a.t1(new a94(2, new eqb(2, i), 1003));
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
        ktbVar.g(2);
        ktbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
