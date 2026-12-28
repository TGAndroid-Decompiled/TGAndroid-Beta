package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class ty5 extends AbstractOwnableSynchronizer implements Runnable {
    public final k1f a;

    public ty5(k1f k1fVar) {
        this.a = k1fVar;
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
