package defpackage;

import android.os.Looper;
public final class vs extends y8f {
    public static volatile vs b;
    public final ff3 a = new ff3();

    public static vs a() {
        if (b != null) {
            return b;
        }
        synchronized (vs.class) {
            if (b == null) {
                b = new vs();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        ff3 ff3Var = this.a;
        if (ff3Var.c == null) {
            synchronized (ff3Var.a) {
                if (ff3Var.c == null) {
                    ff3Var.c = ff3.a(Looper.getMainLooper());
                }
            }
        }
        ff3Var.c.post(runnable);
    }
}
