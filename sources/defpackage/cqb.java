package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class cqb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final za0 g;

    public cqb(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        za0 za0Var = this.g;
        v4c v4cVar = (v4c) za0Var.e;
        ktb ktbVar = (ktb) za0Var.f;
        o94 o94Var = (o94) za0Var.a;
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
            y0.g(l, v4cVar);
            k -= spc.i0(v4cVar.e);
            j = spc.i0(v4cVar.d);
        } else if (k0 != -1) {
            j = o94Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean i = o94Var.i();
        if (i && j != -9223372036854775807L && k >= j) {
            ((itb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i2 = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i2) {
                    ((j94) za0Var.c).a.t1(new a94(2, new eqb(3, i2), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            ktbVar.g(3);
            ktbVar.a.sendEmptyMessageDelayed(3, i2);
            return;
        }
        ktbVar.g(3);
        if (i && j != -9223372036854775807L) {
            ktbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / o94Var.f().a));
        }
        this.e = false;
    }
}
