package defpackage;

import sun.misc.Unsafe;
public class ni6 {
    public static final long a = wx.a.objectFieldOffset(ni6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new pi6(8, false);

    public final boolean a(Runnable runnable) {
        ni6 ni6Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = a;
            pi6 pi6Var = (pi6) unsafe.getObjectVolatile(this, j);
            int a2 = pi6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    ni6Var = this;
                } else {
                    return false;
                }
            } else {
                pi6 c = pi6Var.c();
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    ni6Var = this;
                    if (!unsafe2.compareAndSwapObject(ni6Var, a, pi6Var, c) && unsafe2.getObjectVolatile(ni6Var, j) == pi6Var) {
                        this = ni6Var;
                    }
                }
            }
            this = ni6Var;
        }
    }

    public final void b() {
        ni6 ni6Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = a;
            pi6 pi6Var = (pi6) unsafe.getObjectVolatile(this, j);
            if (pi6Var.b()) {
                return;
            }
            pi6 c = pi6Var.c();
            while (true) {
                ni6Var = this;
                if (!wx.a.compareAndSwapObject(ni6Var, a, pi6Var, c) && wx.a.getObjectVolatile(ni6Var, j) == pi6Var) {
                    this = ni6Var;
                }
            }
            this = ni6Var;
        }
    }

    public final int c() {
        pi6 pi6Var = (pi6) wx.a.getObjectVolatile(this, a);
        pi6Var.getClass();
        long longVolatile = wx.a.getLongVolatile(pi6Var, pi6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        ni6 ni6Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = a;
            pi6 pi6Var = (pi6) unsafe.getObjectVolatile(this, j);
            Object d = pi6Var.d();
            if (d != pi6.e) {
                return d;
            }
            pi6 c = pi6Var.c();
            while (true) {
                ni6Var = this;
                if (!wx.a.compareAndSwapObject(ni6Var, a, pi6Var, c) && wx.a.getObjectVolatile(ni6Var, j) == pi6Var) {
                    this = ni6Var;
                }
            }
            this = ni6Var;
        }
    }
}
