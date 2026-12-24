package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class p46 extends AbstractOwnableSynchronizer implements Runnable {
    public final nrc a;

    public p46(nrc nrcVar) {
        this.a = nrcVar;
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
