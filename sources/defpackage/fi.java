package defpackage;

import java.util.function.ToLongFunction;
public final class fi implements ToLongFunction {
    public final byte a;

    public fi(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((s67) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((mr7) obj).e;
            case 3:
                return ((mr7) obj).e;
            case 4:
                s67 s67Var = ((n4b) obj).b;
                if (s67Var == null) {
                    return 0L;
                }
                return s67Var.k.date;
            case 5:
                return ((bwc) obj).I;
            default:
                return ((bwc) obj).J;
        }
    }
}
