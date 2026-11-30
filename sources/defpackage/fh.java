package defpackage;

import java.util.function.ToLongFunction;
public final class fh implements ToLongFunction {
    public final byte a;

    public fh(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((a77) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ks7) obj).e;
            case 3:
                return ((ks7) obj).e;
            case 4:
                a77 a77Var = ((n5b) obj).b;
                if (a77Var == null) {
                    return 0L;
                }
                return a77Var.k.date;
            case 5:
                return ((cxc) obj).I;
            default:
                return ((cxc) obj).J;
        }
    }
}
