package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class tk0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final h57 d;

    public tk0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, h57 h57Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = h57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h57 h57Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && h57Var != null) {
                    h57Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && h57Var != null) {
                    h57Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && h57Var != null) {
                    h57Var.run();
                    return;
                }
                return;
        }
    }
}
