package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class mr3 implements nr3 {
    public final ScheduledFuture a;

    public mr3(ScheduledFuture scheduledFuture) {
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
