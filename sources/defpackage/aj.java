package defpackage;

import java.util.function.ToLongFunction;
public final class aj implements ToLongFunction {
    public final byte a;

    public aj(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((fi7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((g58) obj).e;
            case 3:
                return ((g58) obj).e;
            case 4:
                fi7 fi7Var = ((jlb) obj).b;
                if (fi7Var == null) {
                    return 0L;
                }
                return fi7Var.k.date;
            case 5:
                return ((lgd) obj).I;
            default:
                return ((lgd) obj).J;
        }
    }
}
