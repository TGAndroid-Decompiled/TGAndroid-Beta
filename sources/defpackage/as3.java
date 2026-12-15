package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class as3 implements bs3 {
    public final ScheduledFuture a;

    public as3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
