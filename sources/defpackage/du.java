package defpackage;
public abstract class du {
    public static final int a;

    static {
        Object oi9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            oi9Var = ggb.b(property);
        } catch (Throwable th) {
            oi9Var = new oi9(th);
        }
        if (oi9Var instanceof oi9) {
            oi9Var = null;
        }
        Integer num = (Integer) oi9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
