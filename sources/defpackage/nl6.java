package defpackage;

import sun.misc.Unsafe;
public class nl6 {
    public static final long a = ny.a.objectFieldOffset(nl6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new pl6(8, false);

    public final boolean a(Runnable runnable) {
        nl6 nl6Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = a;
            pl6 pl6Var = (pl6) unsafe.getObjectVolatile(this, j);
            int a2 = pl6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    nl6Var = this;
                } else {
                    return false;
                }
            } else {
                pl6 c = pl6Var.c();
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    nl6Var = this;
                    if (!unsafe2.compareAndSwapObject(nl6Var, a, pl6Var, c) && unsafe2.getObjectVolatile(nl6Var, j) == pl6Var) {
                        this = nl6Var;
                    }
                }
            }
            this = nl6Var;
        }
    }

    public final void b() {
        nl6 nl6Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = a;
            pl6 pl6Var = (pl6) unsafe.getObjectVolatile(this, j);
            if (pl6Var.b()) {
                return;
            }
            pl6 c = pl6Var.c();
            while (true) {
                nl6Var = this;
                if (!ny.a.compareAndSwapObject(nl6Var, a, pl6Var, c) && ny.a.getObjectVolatile(nl6Var, j) == pl6Var) {
                    this = nl6Var;
                }
            }
            this = nl6Var;
        }
    }

    public final int c() {
        pl6 pl6Var = (pl6) ny.a.getObjectVolatile(this, a);
        pl6Var.getClass();
        long longVolatile = ny.a.getLongVolatile(pl6Var, pl6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        nl6 nl6Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = a;
            pl6 pl6Var = (pl6) unsafe.getObjectVolatile(this, j);
            Object d = pl6Var.d();
            if (d != pl6.e) {
                return d;
            }
            pl6 c = pl6Var.c();
            while (true) {
                nl6Var = this;
                if (!ny.a.compareAndSwapObject(nl6Var, a, pl6Var, c) && ny.a.getObjectVolatile(nl6Var, j) == pl6Var) {
                    this = nl6Var;
                }
            }
            this = nl6Var;
        }
    }
}
