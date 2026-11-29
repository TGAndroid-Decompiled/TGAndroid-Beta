package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class ikf extends AbstractOwnableSynchronizer implements Runnable {
    public final i9c a;

    public ikf(i9c i9cVar) {
        this.a = i9cVar;
    }

    public static void a(ikf ikfVar, Thread thread) {
        ikfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
