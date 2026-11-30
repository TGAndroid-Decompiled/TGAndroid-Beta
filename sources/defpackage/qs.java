package defpackage;
public abstract class qs {
    public static final int a;

    static {
        Object xh9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            xh9Var = ihb.b(property);
        } catch (Throwable th) {
            xh9Var = new xh9(th);
        }
        if (xh9Var instanceof xh9) {
            xh9Var = null;
        }
        Integer num = (Integer) xh9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
