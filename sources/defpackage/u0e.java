package defpackage;

import java.util.concurrent.CancellationException;
public final class u0e {
    public static final u0e b;
    public static final u0e c;
    public final CancellationException a;

    static {
        if (mcf.d) {
            c = null;
            b = null;
            return;
        }
        c = new u0e(null);
        b = new u0e(null);
    }

    public u0e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
