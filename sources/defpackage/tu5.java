package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class tu5 extends AbstractOwnableSynchronizer implements Runnable {
    public final gbc a;

    public tu5(gbc gbcVar) {
        this.a = gbcVar;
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
