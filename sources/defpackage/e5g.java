package defpackage;

import java.util.concurrent.CancellationException;
public final class e5g {
    public static final e5g b;
    public static final e5g c;
    public final CancellationException a;

    static {
        if (sgh.d) {
            c = null;
            b = null;
            return;
        }
        c = new e5g(null);
        b = new e5g(null);
    }

    public e5g(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
