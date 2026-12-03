package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class qs9 implements Runnable {
    public final byte a;
    public final at9 b;
    public final mu9 c;
    public final long d;

    public qs9(at9 at9Var, mu9 mu9Var, long j, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = mu9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                at9Var.c.post(new qs9(at9Var, this.c, this.d, (byte) 1));
                return;
            default:
                at9 at9Var2 = this.b;
                mu9 mu9Var = this.c;
                long j = this.d;
                if (at9Var2.U && at9Var2.F == mu9Var) {
                    et9 et9Var = at9Var2.j;
                    et9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + at9.x(j));
                    tu9 tu9Var = (tu9) at9Var2.k.b;
                    Handler handler = tu9Var.i;
                    do4 do4Var = tu9Var.d;
                    Objects.requireNonNull(do4Var);
                    handler.post(new n99(do4Var, (byte) 22));
                    return;
                }
                return;
        }
    }
}
