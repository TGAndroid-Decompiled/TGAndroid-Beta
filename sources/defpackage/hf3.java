package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class hf3 implements lf3 {
    public final byte a;
    public final kf3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public hf3(kf3 kf3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = kf3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(jcd jcdVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        kf3 kf3Var = this.b;
        switch (b) {
            case 0:
                return kf3Var.b.scheduleAtFixedRate(new if3(kf3Var, runnable, jcdVar, (byte) 0), this.d, this.e, this.f);
            default:
                return kf3Var.b.scheduleWithFixedDelay(new if3(kf3Var, runnable, jcdVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
