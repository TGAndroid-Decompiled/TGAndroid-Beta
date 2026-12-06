package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class ej0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final rw6 d;

    public ej0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, rw6 rw6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = rw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rw6 rw6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && rw6Var != null) {
                    rw6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && rw6Var != null) {
                    rw6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && rw6Var != null) {
                    rw6Var.run();
                    return;
                }
                return;
        }
    }
}
