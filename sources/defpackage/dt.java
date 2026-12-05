package defpackage;
public abstract class dt {
    public static final int a;

    static {
        Object xk9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            xk9Var = ukb.b(property);
        } catch (Throwable th) {
            xk9Var = new xk9(th);
        }
        if (xk9Var instanceof xk9) {
            xk9Var = null;
        }
        Integer num = (Integer) xk9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
