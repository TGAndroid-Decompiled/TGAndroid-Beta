package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class jj0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final wx6 d;

    public jj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, wx6 wx6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = wx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx6 wx6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && wx6Var != null) {
                    wx6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && wx6Var != null) {
                    wx6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && wx6Var != null) {
                    wx6Var.run();
                    return;
                }
                return;
        }
    }
}
