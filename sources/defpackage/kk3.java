package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class kk3 implements ok3 {
    public final byte a;
    public final nk3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public kk3(nk3 nk3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = nk3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture b(bw6 bw6Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        nk3 nk3Var = this.b;
        switch (b) {
            case 0:
                return nk3Var.b.scheduleAtFixedRate(new lk3(nk3Var, runnable, bw6Var, (byte) 0), this.d, this.e, this.f);
            default:
                return nk3Var.b.scheduleWithFixedDelay(new lk3(nk3Var, runnable, bw6Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
