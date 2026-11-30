package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class he3 implements le3 {
    public final byte a;
    public final ke3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public he3(ke3 ke3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = ke3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(wbd wbdVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        ke3 ke3Var = this.b;
        switch (b) {
            case 0:
                return ke3Var.b.scheduleAtFixedRate(new ie3(ke3Var, runnable, wbdVar, (byte) 0), this.d, this.e, this.f);
            default:
                return ke3Var.b.scheduleWithFixedDelay(new ie3(ke3Var, runnable, wbdVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
