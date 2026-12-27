package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class dk3 implements ik3 {
    public final byte a;
    public final gk3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public dk3(gk3 gk3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture b(hk3 hk3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                return gk3Var.b.scheduleAtFixedRate(new ek3(gk3Var, runnable, hk3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return gk3Var.b.scheduleWithFixedDelay(new ek3(gk3Var, runnable, hk3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
