package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class jei extends AbstractOwnableSynchronizer implements Runnable {
    public final k1f a;

    public jei(k1f k1fVar) {
        this.a = k1fVar;
    }

    public static void a(jei jeiVar, Thread thread) {
        jeiVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
