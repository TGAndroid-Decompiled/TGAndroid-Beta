package defpackage;
public abstract class qt {
    public static final int a;

    static {
        Object xm9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            xm9Var = fnb.b(property);
        } catch (Throwable th) {
            xm9Var = new xm9(th);
        }
        if (xm9Var instanceof xm9) {
            xm9Var = null;
        }
        Integer num = (Integer) xm9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
