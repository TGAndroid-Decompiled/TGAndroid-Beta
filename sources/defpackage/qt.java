package defpackage;
public abstract class qt {
    public static final int a;

    static {
        Object an9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            an9Var = mnb.b(property);
        } catch (Throwable th) {
            an9Var = new an9(th);
        }
        if (an9Var instanceof an9) {
            an9Var = null;
        }
        Integer num = (Integer) an9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
