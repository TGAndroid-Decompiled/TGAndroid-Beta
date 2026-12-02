package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class er3 implements fr3 {
    public final ScheduledFuture a;

    public er3(ScheduledFuture scheduledFuture) {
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
