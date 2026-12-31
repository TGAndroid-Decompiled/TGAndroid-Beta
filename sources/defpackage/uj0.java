package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class uj0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final ft6 d;

    public uj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, ft6 ft6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = ft6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ft6 ft6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ft6Var != null) {
                    ft6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ft6Var != null) {
                    ft6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ft6Var != null) {
                    ft6Var.run();
                    return;
                }
                return;
        }
    }
}
