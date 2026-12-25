package defpackage;

import sun.misc.Unsafe;
public class dr6 {
    public static final long a = ez.a.objectFieldOffset(dr6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new fr6(8, false);

    public final boolean a(Runnable runnable) {
        dr6 dr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            fr6 fr6Var = (fr6) unsafe.getObjectVolatile(this, j);
            int a2 = fr6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    dr6Var = this;
                } else {
                    return false;
                }
            } else {
                fr6 c = fr6Var.c();
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    dr6Var = this;
                    if (!unsafe2.compareAndSwapObject(dr6Var, a, fr6Var, c) && unsafe2.getObjectVolatile(dr6Var, j) == fr6Var) {
                        this = dr6Var;
                    }
                }
            }
            this = dr6Var;
        }
    }

    public final void b() {
        dr6 dr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            fr6 fr6Var = (fr6) unsafe.getObjectVolatile(this, j);
            if (fr6Var.b()) {
                return;
            }
            fr6 c = fr6Var.c();
            while (true) {
                dr6Var = this;
                if (!ez.a.compareAndSwapObject(dr6Var, a, fr6Var, c) && ez.a.getObjectVolatile(dr6Var, j) == fr6Var) {
                    this = dr6Var;
                }
            }
            this = dr6Var;
        }
    }

    public final int c() {
        fr6 fr6Var = (fr6) ez.a.getObjectVolatile(this, a);
        fr6Var.getClass();
        long longVolatile = ez.a.getLongVolatile(fr6Var, fr6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        dr6 dr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            fr6 fr6Var = (fr6) unsafe.getObjectVolatile(this, j);
            Object d = fr6Var.d();
            if (d != fr6.e) {
                return d;
            }
            fr6 c = fr6Var.c();
            while (true) {
                dr6Var = this;
                if (!ez.a.compareAndSwapObject(dr6Var, a, fr6Var, c) && ez.a.getObjectVolatile(dr6Var, j) == fr6Var) {
                    this = dr6Var;
                }
            }
            this = dr6Var;
        }
    }
}
