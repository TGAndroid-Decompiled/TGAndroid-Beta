package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class ew9 implements Runnable {
    public final byte a;
    public final nw9 b;
    public final zx9 c;
    public final long d;

    public ew9(nw9 nw9Var, zx9 zx9Var, long j, byte b) {
        this.a = b;
        this.b = nw9Var;
        this.c = zx9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nw9 nw9Var = this.b;
                nw9Var.c.post(new ew9(nw9Var, this.c, this.d, (byte) 1));
                return;
            default:
                nw9 nw9Var2 = this.b;
                zx9 zx9Var = this.c;
                long j = this.d;
                if (nw9Var2.U && nw9Var2.F == zx9Var) {
                    rw9 rw9Var = nw9Var2.j;
                    rw9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + nw9.y(j));
                    gy9 gy9Var = (gy9) nw9Var2.k.b;
                    Handler handler = gy9Var.i;
                    xl4 xl4Var = gy9Var.d;
                    Objects.requireNonNull(xl4Var);
                    handler.post(new jv9(xl4Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
