package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class ex5 extends AbstractOwnableSynchronizer implements Runnable {
    public final oec a;

    public ex5(oec oecVar) {
        this.a = oecVar;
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
