package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class prf extends AbstractOwnableSynchronizer implements Runnable {
    public final hgc a;

    public prf(hgc hgcVar) {
        this.a = hgcVar;
    }

    public static void a(prf prfVar, Thread thread) {
        prfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
