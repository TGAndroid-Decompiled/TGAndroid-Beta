package defpackage;

import android.os.SystemClock;
public final class lmb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final ya0 e;

    public lmb(ya0 ya0Var, int i) {
        this.e = ya0Var;
        this.a = i;
    }

    public final void a() {
        ya0 ya0Var = this.e;
        kpb kpbVar = (kpb) ya0Var.f;
        b94 b94Var = (b94) ya0Var.a;
        int v0 = b94Var.v0();
        if (b94Var.s() && b94Var.h() != 1 && b94Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((ipb) ya0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((w84) ya0Var.c).a.t1(new n84(2, new mmb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            kpbVar.g(4);
            kpbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            kpbVar.g(4);
        }
        this.c = false;
    }
}
