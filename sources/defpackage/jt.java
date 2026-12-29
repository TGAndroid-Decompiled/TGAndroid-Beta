package defpackage;

import android.os.Looper;
public final class jt extends l3i {
    public static volatile jt b;
    public final sf3 a = new sf3();

    public static jt a() {
        if (b != null) {
            return b;
        }
        synchronized (jt.class) {
            if (b == null) {
                b = new jt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        sf3 sf3Var = this.a;
        if (sf3Var.c == null) {
            synchronized (sf3Var.a) {
                if (sf3Var.c == null) {
                    sf3Var.c = sf3.a(Looper.getMainLooper());
                }
            }
        }
        sf3Var.c.post(runnable);
    }
}
