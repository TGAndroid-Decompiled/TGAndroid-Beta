package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class fpf extends AbstractOwnableSynchronizer implements Runnable {
    public final udc a;

    public fpf(udc udcVar) {
        this.a = udcVar;
    }

    public static void a(fpf fpfVar, Thread thread) {
        fpfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
