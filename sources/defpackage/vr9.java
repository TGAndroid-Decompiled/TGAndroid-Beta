package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class vr9 implements Runnable {
    public final byte a;
    public final fs9 b;
    public final st9 c;
    public final long d;

    public vr9(fs9 fs9Var, st9 st9Var, long j, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = st9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fs9 fs9Var = this.b;
                fs9Var.c.post(new vr9(fs9Var, this.c, this.d, (byte) 1));
                return;
            default:
                fs9 fs9Var2 = this.b;
                st9 st9Var = this.c;
                long j = this.d;
                if (fs9Var2.U && fs9Var2.F == st9Var) {
                    js9 js9Var = fs9Var2.j;
                    js9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + fs9.x(j));
                    zt9 zt9Var = (zt9) fs9Var2.k.b;
                    Handler handler = zt9Var.i;
                    th4 th4Var = zt9Var.d;
                    Objects.requireNonNull(th4Var);
                    handler.post(new r89(th4Var, (byte) 22));
                    return;
                }
                return;
        }
    }
}
