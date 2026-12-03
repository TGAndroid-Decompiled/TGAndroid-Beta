package defpackage;

import java.util.function.ToLongFunction;
public final class nh implements ToLongFunction {
    public final byte a;

    public nh(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((u87) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((eu7) obj).e;
            case 3:
                return ((eu7) obj).e;
            case 4:
                u87 u87Var = ((m7b) obj).b;
                if (u87Var == null) {
                    return 0L;
                }
                return u87Var.k.date;
            case 5:
                return ((dzc) obj).I;
            default:
                return ((dzc) obj).J;
        }
    }
}
