package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class cs3 implements ds3 {
    public final ScheduledFuture a;

    public cs3(ScheduledFuture scheduledFuture) {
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
