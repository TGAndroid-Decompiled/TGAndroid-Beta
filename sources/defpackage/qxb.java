package defpackage;

import android.os.SystemClock;
public final class qxb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final ic0 e;

    public qxb(ic0 ic0Var, int i) {
        this.e = ic0Var;
        this.a = i;
    }

    public final void a() {
        ic0 ic0Var = this.e;
        a1c a1cVar = (a1c) ic0Var.f;
        td4 td4Var = (td4) ic0Var.a;
        int v0 = td4Var.v0();
        if (td4Var.s() && td4Var.h() != 1 && td4Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((y0c) ic0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((nd4) ic0Var.c).a.w1(new cd4(2, new rxb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            a1cVar.i(4);
            a1cVar.k(4, i);
            return;
        }
        if (this.c) {
            a1cVar.i(4);
        }
        this.c = false;
    }
}
