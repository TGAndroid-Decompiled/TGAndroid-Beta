package defpackage;

import java.util.concurrent.CancellationException;
public final class v3 {
    public static final v3 c;
    public static final v3 d;
    public final boolean a;
    public final CancellationException b;

    static {
        if (d4.d) {
            d = null;
            c = null;
            return;
        }
        d = new v3(false, null);
        c = new v3(true, null);
    }

    public v3(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
