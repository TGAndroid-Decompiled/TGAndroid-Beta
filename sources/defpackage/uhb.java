package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class uhb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final q90 g;

    public uhb(q90 q90Var, int i) {
        this.g = q90Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        q90 q90Var = this.g;
        uvb uvbVar = (uvb) q90Var.e;
        ukb ukbVar = (ukb) q90Var.f;
        d74 d74Var = (d74) q90Var.a;
        xvb y0 = d74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(d74Var.A());
        }
        int k0 = d74Var.k0();
        int L = d74Var.L();
        long k = d74Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, uvbVar);
            k -= egc.i0(uvbVar.e);
            j = egc.i0(uvbVar.d);
        } else if (k0 != -1) {
            j = d74Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean i = d74Var.i();
        if (i && j != -9223372036854775807L && k >= j) {
            ((skb) q90Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i2 = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i2) {
                    ((y64) q90Var.c).a.t1(new p64(2, new whb(3, i2), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            ukbVar.g(3);
            ukbVar.a.sendEmptyMessageDelayed(3, i2);
            return;
        }
        ukbVar.g(3);
        if (i && j != -9223372036854775807L) {
            ukbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / d74Var.f().a));
        }
        this.e = false;
    }
}
