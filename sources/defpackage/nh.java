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
                return ((e97) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((pv7) obj).e;
            case 3:
                return ((pv7) obj).e;
            case 4:
                e97 e97Var = ((z8b) obj).b;
                if (e97Var == null) {
                    return 0L;
                }
                return e97Var.k.date;
            case 5:
                return ((s0d) obj).I;
            default:
                return ((s0d) obj).J;
        }
    }
}
