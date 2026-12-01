package defpackage;

import android.os.SystemClock;
public final class ajb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final aa0 e;

    public ajb(aa0 aa0Var, int i) {
        this.e = aa0Var;
        this.a = i;
    }

    public final void a() {
        aa0 aa0Var = this.e;
        zlb zlbVar = (zlb) aa0Var.f;
        z74 z74Var = (z74) aa0Var.a;
        int v0 = z74Var.v0();
        if (z74Var.s() && z74Var.h() != 1 && z74Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((xlb) aa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((u74) aa0Var.c).a.t1(new l74(2, new bjb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            zlbVar.g(4);
            zlbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            zlbVar.g(4);
        }
        this.c = false;
    }
}
