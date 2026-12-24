package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class kj0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final lz6 d;

    public kj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, lz6 lz6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = lz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lz6 lz6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && lz6Var != null) {
                    lz6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && lz6Var != null) {
                    lz6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && lz6Var != null) {
                    lz6Var.run();
                    return;
                }
                return;
        }
    }
}
