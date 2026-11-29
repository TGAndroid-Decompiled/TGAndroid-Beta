package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class vgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final qa0 i;

    public vgb(qa0 qa0Var, int i) {
        this.i = qa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        qa0 qa0Var = this.i;
        xjb xjbVar = (xjb) qa0Var.f;
        v74 v74Var = (v74) qa0Var.a;
        if (v74Var.h() == 2 && v74Var.s() && v74Var.v0() == 0) {
            cvb y0 = v74Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(v74Var.A());
            }
            int k0 = v74Var.k0();
            int L = v74Var.L();
            long b0 = v74Var.b0();
            long max = Math.max(0L, v74Var.o() - Math.max(0L, b0 - v74Var.k()));
            if (l != null && k0 == -1) {
                b0 -= ifc.i0(y0.g(l, (zub) qa0Var.e).e);
            }
            ((vjb) qa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((q74) qa0Var.c).a.t1(new i74(2, new zgb(1, i), 1003));
                        return;
                    }
                    return;
                }
            } else {
                obj = l;
            }
            this.g = true;
            this.h = elapsedRealtime;
            this.b = obj;
            this.c = k0;
            this.d = L;
            this.e = b0;
            this.f = max;
            xjbVar.g(1);
            xjbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            xjbVar.g(1);
        }
        this.g = false;
    }
}
