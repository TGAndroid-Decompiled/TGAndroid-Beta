package defpackage;

import java.util.function.ToLongFunction;
public final class pf implements ToLongFunction {
    public final byte a;

    public pf(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((dc7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((cz7) obj).e;
            case 3:
                return ((cz7) obj).e;
            case 4:
                dc7 dc7Var = ((qbb) obj).b;
                if (dc7Var == null) {
                    return 0L;
                }
                return dc7Var.k.date;
            case 5:
                return ((ztf) obj).I;
            default:
                return ((ztf) obj).J;
        }
    }
}
