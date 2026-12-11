package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class tu9 implements Runnable {
    public final byte a;
    public final cv9 b;
    public final pw9 c;
    public final long d;

    public tu9(cv9 cv9Var, pw9 pw9Var, long j, byte b) {
        this.a = b;
        this.b = cv9Var;
        this.c = pw9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cv9 cv9Var = this.b;
                cv9Var.c.post(new tu9(cv9Var, this.c, this.d, (byte) 1));
                return;
            default:
                cv9 cv9Var2 = this.b;
                pw9 pw9Var = this.c;
                long j = this.d;
                if (cv9Var2.U && cv9Var2.F == pw9Var) {
                    gv9 gv9Var = cv9Var2.j;
                    gv9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + cv9.y(j));
                    ww9 ww9Var = (ww9) cv9Var2.k.b;
                    Handler handler = ww9Var.i;
                    dd3 dd3Var = ww9Var.d;
                    Objects.requireNonNull(dd3Var);
                    handler.post(new mw9(dd3Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
