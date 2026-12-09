package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class kmb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final ya0 g;

    public kmb(ya0 ya0Var, int i) {
        this.g = ya0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        ya0 ya0Var = this.g;
        l0c l0cVar = (l0c) ya0Var.e;
        kpb kpbVar = (kpb) ya0Var.f;
        b94 b94Var = (b94) ya0Var.a;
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
            y0.g(l, l0cVar);
            k -= wkc.i0(l0cVar.e);
            j = wkc.i0(l0cVar.d);
        } else if (k0 != -1) {
            j = b94Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = b94Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((ipb) ya0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((w84) ya0Var.c).a.t1(new n84(2, new mmb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            kpbVar.g(3);
            kpbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        kpbVar.g(3);
        if (g && j != -9223372036854775807L) {
            kpbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / b94Var.j().a));
        }
        this.e = false;
    }
}
