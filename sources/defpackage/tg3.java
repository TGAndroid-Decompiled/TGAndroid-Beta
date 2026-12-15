package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class tg3 implements xg3 {
    public final byte a;
    public final wg3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public tg3(wg3 wg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = wg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(yi9 yi9Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        wg3 wg3Var = this.b;
        switch (b) {
            case 0:
                return wg3Var.b.scheduleAtFixedRate(new ug3(wg3Var, runnable, yi9Var, (byte) 0), this.d, this.e, this.f);
            default:
                return wg3Var.b.scheduleWithFixedDelay(new ug3(wg3Var, runnable, yi9Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
