package defpackage;

import java.util.concurrent.CancellationException;
public final class u6h {
    public static final u6h b;
    public static final u6h c;
    public final CancellationException a;

    static {
        if (gii.d) {
            c = null;
            b = null;
            return;
        }
        c = new u6h(null);
        b = new u6h(null);
    }

    public u6h(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
