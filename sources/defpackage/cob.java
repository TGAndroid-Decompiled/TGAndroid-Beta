package defpackage;

import android.os.SystemClock;
public final class cob {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final sb0 e;

    public cob(sb0 sb0Var, int i) {
        this.e = sb0Var;
        this.a = i;
    }

    public final void a() {
        sb0 sb0Var = this.e;
        krb krbVar = (krb) sb0Var.f;
        fa4 fa4Var = (fa4) sb0Var.a;
        int v0 = fa4Var.v0();
        if (fa4Var.s() && fa4Var.h() != 1 && fa4Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((irb) sb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((z94) sb0Var.c).a.w1(new o94(2, new dob(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            krbVar.i(4);
            krbVar.k(4, i);
            return;
        }
        if (this.c) {
            krbVar.i(4);
        }
        this.c = false;
    }
}
