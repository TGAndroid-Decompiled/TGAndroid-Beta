package defpackage;

import java.util.function.ToLongFunction;
public final class sf implements ToLongFunction {
    public final byte a;

    public sf(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((z77) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((uu7) obj).e;
            case 3:
                return ((uu7) obj).e;
            case 4:
                z77 z77Var = ((r4b) obj).b;
                if (z77Var == null) {
                    return 0L;
                }
                return z77Var.k.date;
            case 5:
                return ((x1g) obj).I;
            default:
                return ((x1g) obj).J;
        }
    }
}
