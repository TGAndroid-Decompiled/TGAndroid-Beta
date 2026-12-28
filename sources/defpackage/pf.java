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
                return ((xa7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((wx7) obj).e;
            case 3:
                return ((wx7) obj).e;
            case 4:
                xa7 xa7Var = ((x9b) obj).b;
                if (xa7Var == null) {
                    return 0L;
                }
                return xa7Var.k.date;
            case 5:
                return ((gqf) obj).I;
            default:
                return ((gqf) obj).J;
        }
    }
}
