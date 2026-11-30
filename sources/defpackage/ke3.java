package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ke3 implements oe3 {
    public final byte a;
    public final ne3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public ke3(ne3 ne3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = ne3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(pdd pddVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        ne3 ne3Var = this.b;
        switch (b) {
            case 0:
                return ne3Var.b.scheduleAtFixedRate(new le3(ne3Var, runnable, pddVar, (byte) 0), this.d, this.e, this.f);
            default:
                return ne3Var.b.scheduleWithFixedDelay(new le3(ne3Var, runnable, pddVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
