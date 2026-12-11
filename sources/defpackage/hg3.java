package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class hg3 implements lg3 {
    public final byte a;
    public final kg3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public hg3(kg3 kg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = kg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(a55 a55Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        kg3 kg3Var = this.b;
        switch (b) {
            case 0:
                return kg3Var.b.scheduleAtFixedRate(new ig3(kg3Var, runnable, a55Var, (byte) 0), this.d, this.e, this.f);
            default:
                return kg3Var.b.scheduleWithFixedDelay(new ig3(kg3Var, runnable, a55Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
