package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class m3g extends AbstractOwnableSynchronizer implements Runnable {
    public final eqc a;

    public m3g(eqc eqcVar) {
        this.a = eqcVar;
    }

    public static void a(m3g m3gVar, Thread thread) {
        m3gVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
