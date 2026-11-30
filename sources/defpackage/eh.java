package defpackage;

import java.util.function.ToLongFunction;
public final class eh implements ToLongFunction {
    public final byte a;

    public eh(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((y57) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((cr7) obj).e;
            case 3:
                return ((cr7) obj).e;
            case 4:
                y57 y57Var = ((h4b) obj).b;
                if (y57Var == null) {
                    return 0L;
                }
                return y57Var.k.date;
            case 5:
                return ((svc) obj).I;
            default:
                return ((svc) obj).J;
        }
    }
}
