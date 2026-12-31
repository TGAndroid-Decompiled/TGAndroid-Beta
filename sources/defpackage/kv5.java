package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class kv5 extends AbstractOwnableSynchronizer implements Runnable {
    public final idf a;

    public kv5(idf idfVar) {
        this.a = idfVar;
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
