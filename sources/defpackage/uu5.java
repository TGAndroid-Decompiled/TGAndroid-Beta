package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class uu5 extends AbstractOwnableSynchronizer implements Runnable {
    public final jbc a;

    public uu5(jbc jbcVar) {
        this.a = jbcVar;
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
