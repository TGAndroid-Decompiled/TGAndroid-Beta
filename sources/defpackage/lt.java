package defpackage;

import android.os.Looper;
public final class lt extends hci {
    public static volatile lt b;
    public final be3 a = new be3();

    public static lt a() {
        if (b != null) {
            return b;
        }
        synchronized (lt.class) {
            if (b == null) {
                b = new lt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        be3 be3Var = this.a;
        if (be3Var.c == null) {
            synchronized (be3Var.a) {
                if (be3Var.c == null) {
                    be3Var.c = be3.a(Looper.getMainLooper());
                }
            }
        }
        be3Var.c.post(runnable);
    }
}
