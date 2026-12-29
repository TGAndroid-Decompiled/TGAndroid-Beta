package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class ts3 implements us3 {
    public final ScheduledFuture a;

    public ts3(ScheduledFuture scheduledFuture) {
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
