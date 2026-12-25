package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class m46 extends AbstractOwnableSynchronizer implements Runnable {
    public final eqc a;

    public m46(eqc eqcVar) {
        this.a = eqcVar;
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
