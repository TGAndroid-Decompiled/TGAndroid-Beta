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
                return ((s87) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((du7) obj).e;
            case 3:
                return ((du7) obj).e;
            case 4:
                s87 s87Var = ((l7b) obj).b;
                if (s87Var == null) {
                    return 0L;
                }
                return s87Var.k.date;
            case 5:
                return ((czc) obj).I;
            default:
                return ((czc) obj).J;
        }
    }
}
