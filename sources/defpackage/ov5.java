package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class ov5 extends AbstractOwnableSynchronizer implements Runnable {
    public final fcc a;

    public ov5(fcc fccVar) {
        this.a = fccVar;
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
