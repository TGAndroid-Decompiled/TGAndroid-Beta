package defpackage;

import java.util.function.ToLongFunction;
public final class mh implements ToLongFunction {
    public final byte a;

    public mh(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((t87) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((eu7) obj).e;
            case 3:
                return ((eu7) obj).e;
            case 4:
                t87 t87Var = ((m7b) obj).b;
                if (t87Var == null) {
                    return 0L;
                }
                return t87Var.k.date;
            case 5:
                return ((dzc) obj).I;
            default:
                return ((dzc) obj).J;
        }
    }
}
