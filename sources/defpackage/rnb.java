package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class rnb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final za0 g;

    public rnb(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        za0 za0Var = this.g;
        x1c x1cVar = (x1c) za0Var.e;
        rqb rqbVar = (rqb) za0Var.f;
        o94 o94Var = (o94) za0Var.a;
        a2c y0 = o94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(o94Var.A());
        }
        int k0 = o94Var.k0();
        int L = o94Var.L();
        long n = o94Var.n();
        if (l != null && k0 == -1) {
            y0.g(l, x1cVar);
            n -= gmc.i0(x1cVar.e);
            j = gmc.i0(x1cVar.d);
        } else if (k0 != -1) {
            j = o94Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean k = o94Var.k();
        if (k && j != -9223372036854775807L && n >= j) {
            ((pqb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((j94) za0Var.c).a.t1(new a94(2, new tnb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            rqbVar.g(3);
            rqbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        rqbVar.g(3);
        if (k && j != -9223372036854775807L) {
            rqbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - n)) / o94Var.e().a));
        }
        this.e = false;
    }
}
