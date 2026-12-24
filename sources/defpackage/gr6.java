package defpackage;

import sun.misc.Unsafe;
public class gr6 {
    public static final long a = ez.a.objectFieldOffset(gr6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new ir6(8, false);

    public final boolean a(Runnable runnable) {
        gr6 gr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            ir6 ir6Var = (ir6) unsafe.getObjectVolatile(this, j);
            int a2 = ir6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    gr6Var = this;
                } else {
                    return false;
                }
            } else {
                ir6 c = ir6Var.c();
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    gr6Var = this;
                    if (!unsafe2.compareAndSwapObject(gr6Var, a, ir6Var, c) && unsafe2.getObjectVolatile(gr6Var, j) == ir6Var) {
                        this = gr6Var;
                    }
                }
            }
            this = gr6Var;
        }
    }

    public final void b() {
        gr6 gr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            ir6 ir6Var = (ir6) unsafe.getObjectVolatile(this, j);
            if (ir6Var.b()) {
                return;
            }
            ir6 c = ir6Var.c();
            while (true) {
                gr6Var = this;
                if (!ez.a.compareAndSwapObject(gr6Var, a, ir6Var, c) && ez.a.getObjectVolatile(gr6Var, j) == ir6Var) {
                    this = gr6Var;
                }
            }
            this = gr6Var;
        }
    }

    public final int c() {
        ir6 ir6Var = (ir6) ez.a.getObjectVolatile(this, a);
        ir6Var.getClass();
        long longVolatile = ez.a.getLongVolatile(ir6Var, ir6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        gr6 gr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            ir6 ir6Var = (ir6) unsafe.getObjectVolatile(this, j);
            Object d = ir6Var.d();
            if (d != ir6.e) {
                return d;
            }
            ir6 c = ir6Var.c();
            while (true) {
                gr6Var = this;
                if (!ez.a.compareAndSwapObject(gr6Var, a, ir6Var, c) && ez.a.getObjectVolatile(gr6Var, j) == ir6Var) {
                    this = gr6Var;
                }
            }
            this = gr6Var;
        }
    }
}
