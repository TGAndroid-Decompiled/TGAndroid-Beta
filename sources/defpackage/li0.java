package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class li0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final gv6 d;

    public li0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, gv6 gv6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = gv6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gv6 gv6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && gv6Var != null) {
                    gv6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && gv6Var != null) {
                    gv6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && gv6Var != null) {
                    gv6Var.run();
                    return;
                }
                return;
        }
    }
}
