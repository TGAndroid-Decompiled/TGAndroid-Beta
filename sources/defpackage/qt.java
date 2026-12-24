package defpackage;
public abstract class qt {
    public static final int a;

    static {
        Object ap9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ap9Var = qpb.b(property);
        } catch (Throwable th) {
            ap9Var = new ap9(th);
        }
        if (ap9Var instanceof ap9) {
            ap9Var = null;
        }
        Integer num = (Integer) ap9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
