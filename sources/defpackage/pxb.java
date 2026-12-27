package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class pxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final ic0 g;

    public pxb(ic0 ic0Var, int i) {
        this.g = ic0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        ic0 ic0Var = this.g;
        xvd xvdVar = (xvd) ic0Var.e;
        a1c a1cVar = (a1c) ic0Var.f;
        td4 td4Var = (td4) ic0Var.a;
        awd y0 = td4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(td4Var.A());
        }
        int k0 = td4Var.k0();
        int L = td4Var.L();
        long j2 = td4Var.j();
        if (l != null && k0 == -1) {
            y0.g(l, xvdVar);
            j2 -= ghe.n0(xvdVar.e);
            j = ghe.n0(xvdVar.d);
        } else if (k0 != -1) {
            j = td4Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = td4Var.g();
        if (g && j != -9223372036854775807L && j2 >= j) {
            ((y0c) ic0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((nd4) ic0Var.c).a.w1(new cd4(2, new rxb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            a1cVar.i(3);
            a1cVar.k(3, i);
            return;
        }
        a1cVar.i(3);
        if (g && j != -9223372036854775807L) {
            a1cVar.k(3, (int) Math.ceil(((float) (j - j2)) / td4Var.k().a));
        }
        this.e = false;
    }
}
