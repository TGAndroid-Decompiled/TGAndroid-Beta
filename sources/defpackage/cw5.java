package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class cw5 extends AbstractOwnableSynchronizer implements Runnable {
    public final zdc a;

    public cw5(zdc zdcVar) {
        this.a = zdcVar;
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
