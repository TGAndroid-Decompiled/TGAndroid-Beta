package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class kj0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final ly6 d;

    public kj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, ly6 ly6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = ly6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly6 ly6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ly6Var != null) {
                    ly6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ly6Var != null) {
                    ly6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ly6Var != null) {
                    ly6Var.run();
                    return;
                }
                return;
        }
    }
}
