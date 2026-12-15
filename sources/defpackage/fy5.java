package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class fy5 extends AbstractOwnableSynchronizer implements Runnable {
    public final sgc a;

    public fy5(sgc sgcVar) {
        this.a = sgcVar;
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
