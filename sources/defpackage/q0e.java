package defpackage;

import java.io.Closeable;
public abstract class q0e {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                epe.a(th, th2);
            }
        }
    }
}
