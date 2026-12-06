package defpackage;

import sun.misc.Unsafe;
public final class gr3 extends l1a {
    public static final long f = wx.a.objectFieldOffset(gr3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    nfc.c(lye.a(this.e), g7e.a(obj));
                    return;
                } else {
                    fpb.c("Already resumed");
                    return;
                }
            }
            gr3 gr3Var = this;
            if (unsafe.compareAndSwapInt(gr3Var, j, 0, 2)) {
                return;
            }
            this = gr3Var;
        }
    }
}
