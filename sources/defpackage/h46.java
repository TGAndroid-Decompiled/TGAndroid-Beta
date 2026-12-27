package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class h46 extends AbstractOwnableSynchronizer implements Runnable {
    public final rae a;

    public h46(rae raeVar) {
        this.a = raeVar;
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
