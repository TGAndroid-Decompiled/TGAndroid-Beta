package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class pp9 implements Runnable {
    public final byte a;
    public final yp9 b;
    public final mr9 c;
    public final long d;

    public pp9(yp9 yp9Var, mr9 mr9Var, long j, byte b) {
        this.a = b;
        this.b = yp9Var;
        this.c = mr9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yp9 yp9Var = this.b;
                yp9Var.c.post(new pp9(yp9Var, this.c, this.d, (byte) 1));
                return;
            default:
                yp9 yp9Var2 = this.b;
                mr9 mr9Var = this.c;
                long j = this.d;
                if (yp9Var2.U && yp9Var2.F == mr9Var) {
                    cq9 cq9Var = yp9Var2.j;
                    cq9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + yp9.x(j));
                    tr9 tr9Var = (tr9) yp9Var2.k.b;
                    Handler handler = tr9Var.i;
                    hk4 hk4Var = tr9Var.d;
                    Objects.requireNonNull(hk4Var);
                    handler.post(new d89(hk4Var, (byte) 18));
                    return;
                }
                return;
        }
    }
}
