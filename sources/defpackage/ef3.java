package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ef3 implements if3 {
    public final byte a;
    public final hf3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public ef3(hf3 hf3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = hf3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(l25 l25Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        hf3 hf3Var = this.b;
        switch (b) {
            case 0:
                return hf3Var.b.scheduleAtFixedRate(new ff3(hf3Var, runnable, l25Var, (byte) 0), this.d, this.e, this.f);
            default:
                return hf3Var.b.scheduleWithFixedDelay(new ff3(hf3Var, runnable, l25Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
