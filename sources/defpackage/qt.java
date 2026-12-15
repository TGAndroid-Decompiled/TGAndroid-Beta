package defpackage;
public abstract class qt {
    public static final int a;

    static {
        Object dn9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            dn9Var = rnb.b(property);
        } catch (Throwable th) {
            dn9Var = new dn9(th);
        }
        if (dn9Var instanceof dn9) {
            dn9Var = null;
        }
        Integer num = (Integer) dn9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
