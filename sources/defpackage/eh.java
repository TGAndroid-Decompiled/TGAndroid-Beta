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
                return ((a87) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((nt7) obj).e;
            case 3:
                return ((nt7) obj).e;
            case 4:
                a87 a87Var = ((s6b) obj).b;
                if (a87Var == null) {
                    return 0L;
                }
                return a87Var.k.date;
            case 5:
                return ((gyc) obj).I;
            default:
                return ((gyc) obj).J;
        }
    }
}
