package defpackage;

import java.util.function.ToLongFunction;
public final class ai implements ToLongFunction {
    public final byte a;

    public ai(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((ug7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((s38) obj).e;
            case 3:
                return ((s38) obj).e;
            case 4:
                ug7 ug7Var = ((ljb) obj).b;
                if (ug7Var == null) {
                    return 0L;
                }
                return ug7Var.k.date;
            case 5:
                return ((ydd) obj).I;
            default:
                return ((ydd) obj).J;
        }
    }
}
