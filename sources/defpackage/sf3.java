package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class sf3 implements wf3 {
    public final byte a;
    public final vf3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public sf3(vf3 vf3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = vf3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(b93 b93Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        vf3 vf3Var = this.b;
        switch (b) {
            case 0:
                return vf3Var.b.scheduleAtFixedRate(new tf3(vf3Var, runnable, b93Var, (byte) 0), this.d, this.e, this.f);
            default:
                return vf3Var.b.scheduleWithFixedDelay(new tf3(vf3Var, runnable, b93Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
