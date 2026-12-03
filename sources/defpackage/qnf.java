package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class qnf extends AbstractOwnableSynchronizer implements Runnable {
    public final fcc a;

    public qnf(fcc fccVar) {
        this.a = fccVar;
    }

    public static void a(qnf qnfVar, Thread thread) {
        qnfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
