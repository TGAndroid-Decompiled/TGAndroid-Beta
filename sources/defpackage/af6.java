package defpackage;

import sun.misc.Unsafe;
public class af6 {
    public static final long a = ex.a.objectFieldOffset(af6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new cf6(8, false);

    public final boolean a(Runnable runnable) {
        af6 af6Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = a;
            cf6 cf6Var = (cf6) unsafe.getObjectVolatile(this, j);
            int a2 = cf6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    af6Var = this;
                } else {
                    return false;
                }
            } else {
                cf6 c = cf6Var.c();
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    af6Var = this;
                    if (!unsafe2.compareAndSwapObject(af6Var, a, cf6Var, c) && unsafe2.getObjectVolatile(af6Var, j) == cf6Var) {
                        this = af6Var;
                    }
                }
            }
            this = af6Var;
        }
    }

    public final void b() {
        af6 af6Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = a;
            cf6 cf6Var = (cf6) unsafe.getObjectVolatile(this, j);
            if (cf6Var.b()) {
                return;
            }
            cf6 c = cf6Var.c();
            while (true) {
                af6Var = this;
                if (!ex.a.compareAndSwapObject(af6Var, a, cf6Var, c) && ex.a.getObjectVolatile(af6Var, j) == cf6Var) {
                    this = af6Var;
                }
            }
            this = af6Var;
        }
    }

    public final int c() {
        cf6 cf6Var = (cf6) ex.a.getObjectVolatile(this, a);
        cf6Var.getClass();
        long longVolatile = ex.a.getLongVolatile(cf6Var, cf6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        af6 af6Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = a;
            cf6 cf6Var = (cf6) unsafe.getObjectVolatile(this, j);
            Object d = cf6Var.d();
            if (d != cf6.e) {
                return d;
            }
            cf6 c = cf6Var.c();
            while (true) {
                af6Var = this;
                if (!ex.a.compareAndSwapObject(af6Var, a, cf6Var, c) && ex.a.getObjectVolatile(af6Var, j) == cf6Var) {
                    this = af6Var;
                }
            }
            this = af6Var;
        }
    }
}
