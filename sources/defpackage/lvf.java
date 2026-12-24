package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class lvf extends AbstractOwnableSynchronizer implements Runnable {
    public final hjc a;

    public lvf(hjc hjcVar) {
        this.a = hjcVar;
    }

    public static void a(lvf lvfVar, Thread thread) {
        lvfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
