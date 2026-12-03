package defpackage;

import android.os.SystemClock;
public final class ujb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final oa0 e;

    public ujb(oa0 oa0Var, int i) {
        this.e = oa0Var;
        this.a = i;
    }

    public final void a() {
        oa0 oa0Var = this.e;
        tmb tmbVar = (tmb) oa0Var.f;
        u84 u84Var = (u84) oa0Var.a;
        int v0 = u84Var.v0();
        if (u84Var.s() && u84Var.h() != 1 && u84Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((rmb) oa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((p84) oa0Var.c).a.t1(new g84(2, new vjb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            tmbVar.g(4);
            tmbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            tmbVar.g(4);
        }
        this.c = false;
    }
}
