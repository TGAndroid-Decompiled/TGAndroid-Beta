package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class kq3 implements lq3 {
    public final ScheduledFuture a;

    public kq3(ScheduledFuture scheduledFuture) {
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
