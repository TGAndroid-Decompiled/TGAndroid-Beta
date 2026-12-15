package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class gw9 implements Runnable {
    public final byte a;
    public final pw9 b;
    public final by9 c;
    public final long d;

    public gw9(pw9 pw9Var, by9 by9Var, long j, byte b) {
        this.a = b;
        this.b = pw9Var;
        this.c = by9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pw9 pw9Var = this.b;
                pw9Var.c.post(new gw9(pw9Var, this.c, this.d, (byte) 1));
                return;
            default:
                pw9 pw9Var2 = this.b;
                by9 by9Var = this.c;
                long j = this.d;
                if (pw9Var2.U && pw9Var2.F == by9Var) {
                    tw9 tw9Var = pw9Var2.j;
                    tw9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + pw9.y(j));
                    iy9 iy9Var = (iy9) pw9Var2.k.b;
                    Handler handler = iy9Var.i;
                    xl4 xl4Var = iy9Var.d;
                    Objects.requireNonNull(xl4Var);
                    handler.post(new du9(xl4Var, (byte) 4));
                    return;
                }
                return;
        }
    }
}
