package defpackage;

import java.util.concurrent.CancellationException;
public final class f6e {
    public static final f6e b;
    public static final f6e c;
    public final CancellationException a;

    static {
        if (vhf.d) {
            c = null;
            b = null;
            return;
        }
        c = new f6e(null);
        b = new f6e(null);
    }

    public f6e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
