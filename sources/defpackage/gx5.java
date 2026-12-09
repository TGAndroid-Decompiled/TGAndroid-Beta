package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class gx5 extends AbstractOwnableSynchronizer implements Runnable {
    public final tec a;

    public gx5(tec tecVar) {
        this.a = tecVar;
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
