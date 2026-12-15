package defpackage;

import android.os.SystemClock;
public final class cob {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final za0 e;

    public cob(za0 za0Var, int i) {
        this.e = za0Var;
        this.a = i;
    }

    public final void a() {
        za0 za0Var = this.e;
        crb crbVar = (crb) za0Var.f;
        r94 r94Var = (r94) za0Var.a;
        int v0 = r94Var.v0();
        if (r94Var.s() && r94Var.h() != 1 && r94Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((arb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((m94) za0Var.c).a.t1(new d94(2, new dob(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            crbVar.g(4);
            crbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            crbVar.g(4);
        }
        this.c = false;
    }
}
