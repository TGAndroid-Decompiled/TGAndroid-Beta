package defpackage;

import android.os.SystemClock;
public final class gmb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final ya0 e;

    public gmb(ya0 ya0Var, int i) {
        this.e = ya0Var;
        this.a = i;
    }

    public final void a() {
        ya0 ya0Var = this.e;
        gpb gpbVar = (gpb) ya0Var.f;
        a94 a94Var = (a94) ya0Var.a;
        int v0 = a94Var.v0();
        if (a94Var.s() && a94Var.h() != 1 && a94Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((epb) ya0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((v84) ya0Var.c).a.t1(new m84(2, new hmb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            gpbVar.g(4);
            gpbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            gpbVar.g(4);
        }
        this.c = false;
    }
}
