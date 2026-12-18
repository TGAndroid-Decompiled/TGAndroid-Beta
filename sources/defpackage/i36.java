package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class i36 extends AbstractOwnableSynchronizer implements Runnable {
    public final ipc a;

    public i36(ipc ipcVar) {
        this.a = ipcVar;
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
