package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class mk3 implements qk3 {
    public final byte a;
    public final pk3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public mk3(pk3 pk3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = pk3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture b(ew6 ew6Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                return pk3Var.b.scheduleAtFixedRate(new nk3(pk3Var, runnable, ew6Var, (byte) 0), this.d, this.e, this.f);
            default:
                return pk3Var.b.scheduleWithFixedDelay(new nk3(pk3Var, runnable, ew6Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
