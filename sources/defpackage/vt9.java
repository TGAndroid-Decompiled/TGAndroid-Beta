package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class vt9 implements Runnable {
    public final byte a;
    public final fu9 b;
    public final rv9 c;
    public final long d;

    public vt9(fu9 fu9Var, rv9 rv9Var, long j, byte b) {
        this.a = b;
        this.b = fu9Var;
        this.c = rv9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fu9 fu9Var = this.b;
                fu9Var.c.post(new vt9(fu9Var, this.c, this.d, (byte) 1));
                return;
            default:
                fu9 fu9Var2 = this.b;
                rv9 rv9Var = this.c;
                long j = this.d;
                if (fu9Var2.U && fu9Var2.F == rv9Var) {
                    ju9 ju9Var = fu9Var2.j;
                    ju9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + fu9.y(j));
                    yv9 yv9Var = (yv9) fu9Var2.k.b;
                    Handler handler = yv9Var.i;
                    yi4 yi4Var = yv9Var.d;
                    Objects.requireNonNull(yi4Var);
                    handler.post(new l79(yi4Var, (byte) 26));
                    return;
                }
                return;
        }
    }
}
