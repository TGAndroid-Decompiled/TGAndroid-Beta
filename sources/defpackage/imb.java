package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class imb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final ya0 i;

    public imb(ya0 ya0Var, int i) {
        this.i = ya0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        ya0 ya0Var = this.i;
        kpb kpbVar = (kpb) ya0Var.f;
        b94 b94Var = (b94) ya0Var.a;
        if (b94Var.h() == 2 && b94Var.s() && b94Var.v0() == 0) {
            o0c y0 = b94Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(b94Var.A());
            }
            int k0 = b94Var.k0();
            int L = b94Var.L();
            long b0 = b94Var.b0();
            long max = Math.max(0L, b94Var.o() - Math.max(0L, b0 - b94Var.k()));
            if (l != null && k0 == -1) {
                b0 -= wkc.i0(y0.g(l, (l0c) ya0Var.e).e);
            }
            ((ipb) ya0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((w84) ya0Var.c).a.t1(new n84(2, new mmb(1, i), 1003));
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
            kpbVar.g(1);
            kpbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            kpbVar.g(1);
        }
        this.g = false;
    }
}
