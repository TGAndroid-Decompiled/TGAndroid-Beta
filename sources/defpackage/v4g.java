package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class v4g extends AbstractOwnableSynchronizer implements Runnable {
    public final nrc a;

    public v4g(nrc nrcVar) {
        this.a = nrcVar;
    }

    public static void a(v4g v4gVar, Thread thread) {
        v4gVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
