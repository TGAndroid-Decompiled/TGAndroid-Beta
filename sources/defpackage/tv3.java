package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class tv3 implements uv3 {
    public final ScheduledFuture a;

    public tv3(ScheduledFuture scheduledFuture) {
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
