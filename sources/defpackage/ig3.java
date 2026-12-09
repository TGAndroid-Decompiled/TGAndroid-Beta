package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ig3 implements mg3 {
    public final byte a;
    public final lg3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public ig3(lg3 lg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = lg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(xu9 xu9Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        lg3 lg3Var = this.b;
        switch (b) {
            case 0:
                return lg3Var.b.scheduleAtFixedRate(new jg3(lg3Var, runnable, xu9Var, (byte) 0), this.d, this.e, this.f);
            default:
                return lg3Var.b.scheduleWithFixedDelay(new jg3(lg3Var, runnable, xu9Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
