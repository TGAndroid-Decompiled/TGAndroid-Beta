package defpackage;

import android.os.Looper;
public final class vs extends h9f {
    public static volatile vs b;
    public final hf3 a = new hf3();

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
        hf3 hf3Var = this.a;
        if (hf3Var.c == null) {
            synchronized (hf3Var.a) {
                if (hf3Var.c == null) {
                    hf3Var.c = hf3.a(Looper.getMainLooper());
                }
            }
        }
        hf3Var.c.post(runnable);
    }
}
