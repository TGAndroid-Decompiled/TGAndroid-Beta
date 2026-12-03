package defpackage;

import android.os.Looper;
public final class ks extends o6f {
    public static volatile ks b;
    public final xe3 a = new xe3();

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
        xe3 xe3Var = this.a;
        if (xe3Var.c == null) {
            synchronized (xe3Var.a) {
                if (xe3Var.c == null) {
                    xe3Var.c = xe3.a(Looper.getMainLooper());
                }
            }
        }
        xe3Var.c.post(runnable);
    }
}
