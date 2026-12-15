package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class dy5 extends AbstractOwnableSynchronizer implements Runnable {
    public final qgc a;

    public dy5(qgc qgcVar) {
        this.a = qgcVar;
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
