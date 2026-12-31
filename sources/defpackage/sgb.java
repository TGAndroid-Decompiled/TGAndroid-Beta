package defpackage;

import android.os.SystemClock;
public final class sgb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final nb0 e;

    public sgb(nb0 nb0Var, int i) {
        this.e = nb0Var;
        this.a = i;
    }

    public final void a() {
        nb0 nb0Var = this.e;
        zjb zjbVar = (zjb) nb0Var.f;
        e84 e84Var = (e84) nb0Var.a;
        int v0 = e84Var.v0();
        if (e84Var.s() && e84Var.h() != 1 && e84Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((xjb) nb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((y74) nb0Var.c).a.w1(new n74(2, new tgb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            zjbVar.i(4);
            zjbVar.k(4, i);
            return;
        }
        if (this.c) {
            zjbVar.i(4);
        }
        this.c = false;
    }
}
