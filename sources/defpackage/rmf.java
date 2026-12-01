package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class rmf extends AbstractOwnableSynchronizer implements Runnable {
    public final mbc a;

    public rmf(mbc mbcVar) {
        this.a = mbcVar;
    }

    public static void a(rmf rmfVar, Thread thread) {
        rmfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
