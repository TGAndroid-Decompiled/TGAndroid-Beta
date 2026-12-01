package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class nmf extends AbstractOwnableSynchronizer implements Runnable {
    public final gbc a;

    public nmf(gbc gbcVar) {
        this.a = gbcVar;
    }

    public static void a(nmf nmfVar, Thread thread) {
        nmfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
