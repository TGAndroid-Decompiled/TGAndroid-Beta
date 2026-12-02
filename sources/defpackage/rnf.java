package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class rnf extends AbstractOwnableSynchronizer implements Runnable {
    public final fcc a;

    public rnf(fcc fccVar) {
        this.a = fccVar;
    }

    public static void a(rnf rnfVar, Thread thread) {
        rnfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
