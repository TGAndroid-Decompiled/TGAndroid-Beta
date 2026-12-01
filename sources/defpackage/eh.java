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
                return ((z77) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ot7) obj).e;
            case 3:
                return ((ot7) obj).e;
            case 4:
                z77 z77Var = ((t6b) obj).b;
                if (z77Var == null) {
                    return 0L;
                }
                return z77Var.k.date;
            case 5:
                return ((hyc) obj).I;
            default:
                return ((hyc) obj).J;
        }
    }
}
