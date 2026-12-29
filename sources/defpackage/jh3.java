package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class jh3 implements nh3 {
    public final byte a;
    public final mh3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public jh3(mh3 mh3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = mh3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(be3 be3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                return mh3Var.b.scheduleAtFixedRate(new kh3(mh3Var, runnable, be3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return mh3Var.b.scheduleWithFixedDelay(new kh3(mh3Var, runnable, be3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
