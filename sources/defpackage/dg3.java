package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class dg3 implements hg3 {
    public final byte a;
    public final gg3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public dg3(gg3 gg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = gg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(bu9 bu9Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        gg3 gg3Var = this.b;
        switch (b) {
            case 0:
                return gg3Var.b.scheduleAtFixedRate(new eg3(gg3Var, runnable, bu9Var, (byte) 0), this.d, this.e, this.f);
            default:
                return gg3Var.b.scheduleWithFixedDelay(new eg3(gg3Var, runnable, bu9Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
