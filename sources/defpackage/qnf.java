package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class qnf extends AbstractOwnableSynchronizer implements Runnable {
    public final ecc a;

    public qnf(ecc eccVar) {
        this.a = eccVar;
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
