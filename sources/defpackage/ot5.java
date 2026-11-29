package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class ot5 extends AbstractOwnableSynchronizer implements Runnable {
    public final i9c a;

    public ot5(i9c i9cVar) {
        this.a = i9cVar;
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
