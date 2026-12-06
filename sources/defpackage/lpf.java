package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class lpf extends AbstractOwnableSynchronizer implements Runnable {
    public final zdc a;

    public lpf(zdc zdcVar) {
        this.a = zdcVar;
    }

    public static void a(lpf lpfVar, Thread thread) {
        lpfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
