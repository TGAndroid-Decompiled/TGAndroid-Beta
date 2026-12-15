package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class ay5 extends AbstractOwnableSynchronizer implements Runnable {
    public final hgc a;

    public ay5(hgc hgcVar) {
        this.a = hgcVar;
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
