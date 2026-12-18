package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class j2g extends AbstractOwnableSynchronizer implements Runnable {
    public final ipc a;

    public j2g(ipc ipcVar) {
        this.a = ipcVar;
    }

    public static void a(j2g j2gVar, Thread thread) {
        j2gVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
