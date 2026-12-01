package defpackage;

import sun.misc.Unsafe;
public class ch6 {
    public static final long a = dx.a.objectFieldOffset(ch6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new eh6(8, false);

    public final boolean a(Runnable runnable) {
        ch6 ch6Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = a;
            eh6 eh6Var = (eh6) unsafe.getObjectVolatile(this, j);
            int a2 = eh6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    ch6Var = this;
                } else {
                    return false;
                }
            } else {
                eh6 c = eh6Var.c();
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    ch6Var = this;
                    if (!unsafe2.compareAndSwapObject(ch6Var, a, eh6Var, c) && unsafe2.getObjectVolatile(ch6Var, j) == eh6Var) {
                        this = ch6Var;
                    }
                }
            }
            this = ch6Var;
        }
    }

    public final void b() {
        ch6 ch6Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = a;
            eh6 eh6Var = (eh6) unsafe.getObjectVolatile(this, j);
            if (eh6Var.b()) {
                return;
            }
            eh6 c = eh6Var.c();
            while (true) {
                ch6Var = this;
                if (!dx.a.compareAndSwapObject(ch6Var, a, eh6Var, c) && dx.a.getObjectVolatile(ch6Var, j) == eh6Var) {
                    this = ch6Var;
                }
            }
            this = ch6Var;
        }
    }

    public final int c() {
        eh6 eh6Var = (eh6) dx.a.getObjectVolatile(this, a);
        eh6Var.getClass();
        long longVolatile = dx.a.getLongVolatile(eh6Var, eh6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        ch6 ch6Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = a;
            eh6 eh6Var = (eh6) unsafe.getObjectVolatile(this, j);
            Object d = eh6Var.d();
            if (d != eh6.e) {
                return d;
            }
            eh6 c = eh6Var.c();
            while (true) {
                ch6Var = this;
                if (!dx.a.compareAndSwapObject(ch6Var, a, eh6Var, c) && dx.a.getObjectVolatile(ch6Var, j) == eh6Var) {
                    this = ch6Var;
                }
            }
            this = ch6Var;
        }
    }
}
