package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class rgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final nb0 g;

    public rgb(nb0 nb0Var, int i) {
        this.g = nb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        nb0 nb0Var = this.g;
        wye wyeVar = (wye) nb0Var.e;
        zjb zjbVar = (zjb) nb0Var.f;
        e84 e84Var = (e84) nb0Var.a;
        zye y0 = e84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(e84Var.A());
        }
        int k0 = e84Var.k0();
        int L = e84Var.L();
        long k = e84Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, wyeVar);
            k -= pjf.n0(wyeVar.e);
            j = pjf.n0(wyeVar.d);
        } else if (k0 != -1) {
            j = e84Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = e84Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((xjb) nb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((y74) nb0Var.c).a.w1(new n74(2, new tgb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            zjbVar.i(3);
            zjbVar.k(3, i);
            return;
        }
        zjbVar.i(3);
        if (g && j != -9223372036854775807L) {
            zjbVar.k(3, (int) Math.ceil(((float) (j - k)) / e84Var.j().a));
        }
        this.e = false;
    }
}
