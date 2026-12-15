package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class aw9 implements Runnable {
    public final byte a;
    public final jw9 b;
    public final vx9 c;
    public final long d;

    public aw9(jw9 jw9Var, vx9 vx9Var, long j, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = vx9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jw9 jw9Var = this.b;
                jw9Var.c.post(new aw9(jw9Var, this.c, this.d, (byte) 1));
                return;
            default:
                jw9 jw9Var2 = this.b;
                vx9 vx9Var = this.c;
                long j = this.d;
                if (jw9Var2.U && jw9Var2.F == vx9Var) {
                    nw9 nw9Var = jw9Var2.j;
                    nw9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + jw9.y(j));
                    cy9 cy9Var = (cy9) jw9Var2.k.b;
                    Handler handler = cy9Var.i;
                    ul4 ul4Var = cy9Var.d;
                    Objects.requireNonNull(ul4Var);
                    handler.post(new fv9(ul4Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
