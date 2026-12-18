package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ij3 implements mj3 {
    public final byte a;
    public final lj3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public ij3(lj3 lj3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = lj3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture b(uu6 uu6Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        lj3 lj3Var = this.b;
        switch (b) {
            case 0:
                return lj3Var.b.scheduleAtFixedRate(new jj3(lj3Var, runnable, uu6Var, (byte) 0), this.d, this.e, this.f);
            default:
                return lj3Var.b.scheduleWithFixedDelay(new jj3(lj3Var, runnable, uu6Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
