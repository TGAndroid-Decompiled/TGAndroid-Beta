package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class cy5 extends AbstractOwnableSynchronizer implements Runnable {
    public final ogc a;

    public cy5(ogc ogcVar) {
        this.a = ogcVar;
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
