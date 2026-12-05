package defpackage;

import android.os.Looper;
public final class ks extends h8f {
    public static volatile ks b;
    public final we3 a = new we3();

    public static ks a() {
        if (b != null) {
            return b;
        }
        synchronized (ks.class) {
            if (b == null) {
                b = new ks();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        we3 we3Var = this.a;
        if (we3Var.c == null) {
            synchronized (we3Var.a) {
                if (we3Var.c == null) {
                    we3Var.c = we3.a(Looper.getMainLooper());
                }
            }
        }
        we3Var.c.post(runnable);
    }
}
