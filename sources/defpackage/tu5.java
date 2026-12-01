package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class tu5 extends AbstractOwnableSynchronizer implements Runnable {
    public final mbc a;

    public tu5(mbc mbcVar) {
        this.a = mbcVar;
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
