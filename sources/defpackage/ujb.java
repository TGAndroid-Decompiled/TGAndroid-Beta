package defpackage;

import android.os.SystemClock;
public final class ujb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final na0 e;

    public ujb(na0 na0Var, int i) {
        this.e = na0Var;
        this.a = i;
    }

    public final void a() {
        na0 na0Var = this.e;
        tmb tmbVar = (tmb) na0Var.f;
        t84 t84Var = (t84) na0Var.a;
        int v0 = t84Var.v0();
        if (t84Var.s() && t84Var.h() != 1 && t84Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((rmb) na0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((o84) na0Var.c).a.t1(new f84(2, new vjb(4, i), 1003));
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
