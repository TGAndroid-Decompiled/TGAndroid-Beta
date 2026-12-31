package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class opi extends AbstractOwnableSynchronizer implements Runnable {
    public final idf a;

    public opi(idf idfVar) {
        this.a = idfVar;
    }

    public static void a(opi opiVar, Thread thread) {
        opiVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
