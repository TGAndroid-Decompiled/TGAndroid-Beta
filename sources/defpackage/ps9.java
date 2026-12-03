package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class ps9 implements Runnable {
    public final byte a;
    public final zs9 b;
    public final lu9 c;
    public final long d;

    public ps9(zs9 zs9Var, lu9 lu9Var, long j, byte b) {
        this.a = b;
        this.b = zs9Var;
        this.c = lu9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zs9 zs9Var = this.b;
                zs9Var.c.post(new ps9(zs9Var, this.c, this.d, (byte) 1));
                return;
            default:
                zs9 zs9Var2 = this.b;
                lu9 lu9Var = this.c;
                long j = this.d;
                if (zs9Var2.U && zs9Var2.F == lu9Var) {
                    dt9 dt9Var = zs9Var2.j;
                    dt9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + zs9.x(j));
                    su9 su9Var = (su9) zs9Var2.k.b;
                    Handler handler = su9Var.i;
                    bo4 bo4Var = su9Var.d;
                    Objects.requireNonNull(bo4Var);
                    handler.post(new ta9(bo4Var, (byte) 21));
                    return;
                }
                return;
        }
    }
}
