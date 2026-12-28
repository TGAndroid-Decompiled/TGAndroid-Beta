package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class ev9 implements Runnable {
    public final byte a;
    public final ov9 b;
    public final ix9 c;
    public final long d;

    public ev9(ov9 ov9Var, ix9 ix9Var, long j, byte b) {
        this.a = b;
        this.b = ov9Var;
        this.c = ix9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ov9 ov9Var = this.b;
                ov9Var.c.post(new ev9(ov9Var, this.c, this.d, (byte) 1));
                return;
            default:
                ov9 ov9Var2 = this.b;
                ix9 ix9Var = this.c;
                long j = this.d;
                if (ov9Var2.V && ov9Var2.F == ix9Var) {
                    rv9 rv9Var = ov9Var2.j;
                    rv9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + ov9.y(j));
                    ox9 ox9Var = (ox9) ov9Var2.k.b;
                    Handler handler = ox9Var.i;
                    mk4 mk4Var = ox9Var.d;
                    Objects.requireNonNull(mk4Var);
                    handler.post(new fx9(mk4Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
