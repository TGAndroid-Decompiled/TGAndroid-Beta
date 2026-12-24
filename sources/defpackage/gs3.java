package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class gs3 implements hs3 {
    public final ScheduledFuture a;

    public gs3(ScheduledFuture scheduledFuture) {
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
