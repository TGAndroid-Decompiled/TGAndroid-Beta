package defpackage;
public abstract class ps {
    public static final int a;

    static {
        Object yi9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            yi9Var = kib.b(property);
        } catch (Throwable th) {
            yi9Var = new yi9(th);
        }
        if (yi9Var instanceof yi9) {
            yi9Var = null;
        }
        Integer num = (Integer) yi9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
