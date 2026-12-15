package defpackage;

import android.os.SystemClock;
public final class snb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final za0 e;

    public snb(za0 za0Var, int i) {
        this.e = za0Var;
        this.a = i;
    }

    public final void a() {
        za0 za0Var = this.e;
        rqb rqbVar = (rqb) za0Var.f;
        o94 o94Var = (o94) za0Var.a;
        int v0 = o94Var.v0();
        if (o94Var.s() && o94Var.h() != 1 && o94Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((pqb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((j94) za0Var.c).a.t1(new a94(2, new tnb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            rqbVar.g(4);
            rqbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            rqbVar.g(4);
        }
        this.c = false;
    }
}
