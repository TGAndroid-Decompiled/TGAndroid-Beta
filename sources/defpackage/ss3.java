package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class ss3 implements ts3 {
    public final ScheduledFuture a;

    public ss3(ScheduledFuture scheduledFuture) {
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
