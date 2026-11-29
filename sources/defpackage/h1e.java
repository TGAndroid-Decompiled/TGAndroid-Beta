package defpackage;

import java.util.concurrent.CancellationException;
public final class h1e {
    public static final h1e b;
    public static final h1e c;
    public final CancellationException a;

    static {
        if (ycf.d) {
            c = null;
            b = null;
            return;
        }
        c = new h1e(null);
        b = new h1e(null);
    }

    public h1e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
