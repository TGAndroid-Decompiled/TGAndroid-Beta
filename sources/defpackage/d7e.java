package defpackage;

import java.util.concurrent.CancellationException;
public final class d7e {
    public static final d7e b;
    public static final d7e c;
    public final CancellationException a;

    static {
        if (uif.d) {
            c = null;
            b = null;
            return;
        }
        c = new d7e(null);
        b = new d7e(null);
    }

    public d7e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
