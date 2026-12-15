package defpackage;

import java.util.concurrent.CancellationException;
public final class o8e {
    public static final o8e b;
    public static final o8e c;
    public final CancellationException a;

    static {
        if (ekf.d) {
            c = null;
            b = null;
            return;
        }
        c = new o8e(null);
        b = new o8e(null);
    }

    public o8e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
