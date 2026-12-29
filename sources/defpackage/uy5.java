package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class uy5 extends AbstractOwnableSynchronizer implements Runnable {
    public final c5f a;

    public uy5(c5f c5fVar) {
        this.a = c5fVar;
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
