package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class ds3 implements es3 {
    public final ScheduledFuture a;

    public ds3(ScheduledFuture scheduledFuture) {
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
