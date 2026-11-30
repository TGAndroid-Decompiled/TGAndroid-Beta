package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class ts5 extends AbstractOwnableSynchronizer implements Runnable {
    public final x8c a;

    public ts5(x8c x8cVar) {
        this.a = x8cVar;
    }

    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
