package defpackage;

import android.os.SystemClock;
public final class vhb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final q90 e;

    public vhb(q90 q90Var, int i) {
        this.e = q90Var;
        this.a = i;
    }

    public final void a() {
        q90 q90Var = this.e;
        ukb ukbVar = (ukb) q90Var.f;
        d74 d74Var = (d74) q90Var.a;
        int v0 = d74Var.v0();
        if (d74Var.s() && d74Var.h() != 1 && d74Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((skb) q90Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((y64) q90Var.c).a.t1(new p64(2, new whb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            ukbVar.g(4);
            ukbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            ukbVar.g(4);
        }
        this.c = false;
    }
}
