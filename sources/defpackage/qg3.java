package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class qg3 implements ug3 {
    public final byte a;
    public final tg3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public qg3(tg3 tg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = tg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(mnd mndVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                return tg3Var.b.scheduleAtFixedRate(new rg3(tg3Var, runnable, mndVar, (byte) 0), this.d, this.e, this.f);
            default:
                return tg3Var.b.scheduleWithFixedDelay(new rg3(tg3Var, runnable, mndVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
