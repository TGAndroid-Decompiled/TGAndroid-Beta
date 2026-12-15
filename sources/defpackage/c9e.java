package defpackage;

import java.util.concurrent.CancellationException;
public final class c9e {
    public static final c9e b;
    public static final c9e c;
    public final CancellationException a;

    static {
        if (skf.d) {
            c = null;
            b = null;
            return;
        }
        c = new c9e(null);
        b = new c9e(null);
    }

    public c9e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
