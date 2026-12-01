package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class qmf extends AbstractOwnableSynchronizer implements Runnable {
    public final jbc a;

    public qmf(jbc jbcVar) {
        this.a = jbcVar;
    }

    public static void a(qmf qmfVar, Thread thread) {
        qmfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
