package defpackage;

import java.util.function.ToLongFunction;
public final class th implements ToLongFunction {
    public final byte a;

    public th(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((k97) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((wv7) obj).e;
            case 3:
                return ((wv7) obj).e;
            case 4:
                k97 k97Var = ((i9b) obj).b;
                if (k97Var == null) {
                    return 0L;
                }
                return k97Var.k.date;
            case 5:
                return ((z0d) obj).I;
            default:
                return ((z0d) obj).J;
        }
    }
}
