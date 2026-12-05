package defpackage;

import java.io.Closeable;
public abstract class o4e {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                wse.a(th, th2);
            }
        }
    }
}
