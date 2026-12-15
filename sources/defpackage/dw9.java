package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class dw9 implements Runnable {
    public final byte a;
    public final mw9 b;
    public final yx9 c;
    public final long d;

    public dw9(mw9 mw9Var, yx9 yx9Var, long j, byte b) {
        this.a = b;
        this.b = mw9Var;
        this.c = yx9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                mw9 mw9Var = this.b;
                mw9Var.c.post(new dw9(mw9Var, this.c, this.d, (byte) 1));
                return;
            default:
                mw9 mw9Var2 = this.b;
                yx9 yx9Var = this.c;
                long j = this.d;
                if (mw9Var2.U && mw9Var2.F == yx9Var) {
                    qw9 qw9Var = mw9Var2.j;
                    qw9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + mw9.y(j));
                    fy9 fy9Var = (fy9) mw9Var2.k.b;
                    Handler handler = fy9Var.i;
                    wl4 wl4Var = fy9Var.d;
                    Objects.requireNonNull(wl4Var);
                    handler.post(new iv9(wl4Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
