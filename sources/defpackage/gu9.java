package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class gu9 implements Runnable {
    public final byte a;
    public final qu9 b;
    public final cw9 c;
    public final long d;

    public gu9(qu9 qu9Var, cw9 cw9Var, long j, byte b) {
        this.a = b;
        this.b = qu9Var;
        this.c = cw9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qu9 qu9Var = this.b;
                qu9Var.c.post(new gu9(qu9Var, this.c, this.d, (byte) 1));
                return;
            default:
                qu9 qu9Var2 = this.b;
                cw9 cw9Var = this.c;
                long j = this.d;
                if (qu9Var2.U && qu9Var2.F == cw9Var) {
                    uu9 uu9Var = qu9Var2.j;
                    uu9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + qu9.y(j));
                    jw9 jw9Var = (jw9) qu9Var2.k.b;
                    Handler handler = jw9Var.i;
                    kt4 kt4Var = jw9Var.d;
                    Objects.requireNonNull(kt4Var);
                    handler.post(new u79(kt4Var, (byte) 26));
                    return;
                }
                return;
        }
    }
}
