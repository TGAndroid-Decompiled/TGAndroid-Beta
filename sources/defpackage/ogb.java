package defpackage;

import android.os.SystemClock;
public final class ogb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final q90 e;

    public ogb(q90 q90Var, int i) {
        this.e = q90Var;
        this.a = i;
    }

    public final void a() {
        q90 q90Var = this.e;
        njb njbVar = (njb) q90Var.f;
        b74 b74Var = (b74) q90Var.a;
        int v0 = b74Var.v0();
        if (b74Var.s() && b74Var.h() != 1 && b74Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((ljb) q90Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((w64) q90Var.c).a.t1(new n64(2, new pgb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            njbVar.g(4);
            njbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            njbVar.g(4);
        }
        this.c = false;
    }
}
