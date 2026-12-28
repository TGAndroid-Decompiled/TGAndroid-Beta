package defpackage;
public abstract class cu {
    public static final int a;

    static {
        Object im9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            im9Var = plb.b(property);
        } catch (Throwable th) {
            im9Var = new im9(th);
        }
        if (im9Var instanceof im9) {
            im9Var = null;
        }
        Integer num = (Integer) im9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
