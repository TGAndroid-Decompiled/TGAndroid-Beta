package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class nv5 extends AbstractOwnableSynchronizer implements Runnable {
    public final ecc a;

    public nv5(ecc eccVar) {
        this.a = eccVar;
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
