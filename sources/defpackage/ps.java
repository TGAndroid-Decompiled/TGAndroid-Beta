package defpackage;

import android.os.Looper;
public final class ps extends m8f {
    public static volatile ps b;
    public final cf3 a = new cf3();

    public static ps a() {
        if (b != null) {
            return b;
        }
        synchronized (ps.class) {
            if (b == null) {
                b = new ps();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        cf3 cf3Var = this.a;
        if (cf3Var.c == null) {
            synchronized (cf3Var.a) {
                if (cf3Var.c == null) {
                    cf3Var.c = cf3.a(Looper.getMainLooper());
                }
            }
        }
        cf3Var.c.post(runnable);
    }
}
