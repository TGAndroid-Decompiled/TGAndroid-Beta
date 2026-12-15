package defpackage;

import java.util.concurrent.CancellationException;
public final class a9e {
    public static final a9e b;
    public static final a9e c;
    public final CancellationException a;

    static {
        if (qkf.d) {
            c = null;
            b = null;
            return;
        }
        c = new a9e(null);
        b = new a9e(null);
    }

    public a9e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
