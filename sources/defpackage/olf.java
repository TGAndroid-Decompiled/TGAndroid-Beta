package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class olf extends AbstractOwnableSynchronizer implements Runnable {
    public final eac a;

    public olf(eac eacVar) {
        this.a = eacVar;
    }

    public static void a(olf olfVar, Thread thread) {
        olfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
