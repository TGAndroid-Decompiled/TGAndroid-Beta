package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class np3 implements op3 {
    public final ScheduledFuture a;

    public np3(ScheduledFuture scheduledFuture) {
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
