package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ih3 implements mh3 {
    public final byte a;
    public final lh3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public ih3(lh3 lh3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = lh3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(ae3 ae3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                return lh3Var.b.scheduleAtFixedRate(new jh3(lh3Var, runnable, ae3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return lh3Var.b.scheduleWithFixedDelay(new jh3(lh3Var, runnable, ae3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
