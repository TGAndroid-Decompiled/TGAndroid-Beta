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
                return ((qh7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((s48) obj).e;
            case 3:
                return ((s48) obj).e;
            case 4:
                qh7 qh7Var = ((kkb) obj).b;
                if (qh7Var == null) {
                    return 0L;
                }
                return qh7Var.k.date;
            case 5:
                return ((cfd) obj).I;
            default:
                return ((cfd) obj).J;
        }
    }
}
