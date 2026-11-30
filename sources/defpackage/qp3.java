package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class qp3 implements rp3 {
    public final ScheduledFuture a;

    public qp3(ScheduledFuture scheduledFuture) {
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
