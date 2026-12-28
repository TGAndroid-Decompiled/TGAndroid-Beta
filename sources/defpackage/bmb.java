package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class bmb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final sb0 g;

    public bmb(sb0 sb0Var, int i) {
        this.g = sb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        sb0 sb0Var = this.g;
        zme zmeVar = (zme) sb0Var.e;
        cpb cpbVar = (cpb) sb0Var.f;
        ea4 ea4Var = (ea4) sb0Var.a;
        cne y0 = ea4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(ea4Var.A());
        }
        int k0 = ea4Var.k0();
        int L = ea4Var.L();
        long k = ea4Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, zmeVar);
            k -= t7f.n0(zmeVar.e);
            j = t7f.n0(zmeVar.d);
        } else if (k0 != -1) {
            j = ea4Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = ea4Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((apb) sb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((y94) sb0Var.c).a.w1(new n94(2, new dmb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            cpbVar.i(3);
            cpbVar.k(3, i);
            return;
        }
        cpbVar.i(3);
        if (g && j != -9223372036854775807L) {
            cpbVar.k(3, (int) Math.ceil(((float) (j - k)) / ea4Var.j().a));
        }
        this.e = false;
    }
}
