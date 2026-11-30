package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class me3 extends b4 implements ScheduledFuture {
    public final ScheduledFuture n;

    public me3(le3 le3Var) {
        this.n = le3Var.a(new wbd(this, (byte) 28));
    }

    @Override
    public final int compareTo(Delayed delayed) {
        return this.n.compareTo(delayed);
    }

    @Override
    public final void d() {
        boolean z;
        ScheduledFuture scheduledFuture = this.n;
        Object obj = this.a;
        if ((obj instanceof u3) && ((u3) obj).a) {
            z = true;
        } else {
            z = false;
        }
        scheduledFuture.cancel(z);
    }

    @Override
    public final long getDelay(TimeUnit timeUnit) {
        return this.n.getDelay(timeUnit);
    }
}
