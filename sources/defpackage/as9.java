package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class as9 implements Runnable {
    public final byte a;
    public final ks9 b;
    public final wt9 c;
    public final long d;

    public as9(ks9 ks9Var, wt9 wt9Var, long j, byte b) {
        this.a = b;
        this.b = ks9Var;
        this.c = wt9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ks9 ks9Var = this.b;
                ks9Var.c.post(new as9(ks9Var, this.c, this.d, (byte) 1));
                return;
            default:
                ks9 ks9Var2 = this.b;
                wt9 wt9Var = this.c;
                long j = this.d;
                if (ks9Var2.U && ks9Var2.F == wt9Var) {
                    os9 os9Var = ks9Var2.j;
                    os9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + ks9.x(j));
                    du9 du9Var = (du9) ks9Var2.k.b;
                    Handler handler = du9Var.i;
                    th4 th4Var = du9Var.d;
                    Objects.requireNonNull(th4Var);
                    handler.post(new v89(th4Var, (byte) 22));
                    return;
                }
                return;
        }
    }
}
