package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class qy5 extends AbstractOwnableSynchronizer implements Runnable {
    public final hjc a;

    public qy5(hjc hjcVar) {
        this.a = hjcVar;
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
