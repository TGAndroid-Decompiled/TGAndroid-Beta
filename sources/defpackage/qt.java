package defpackage;
public abstract class qt {
    public static final int a;

    static {
        Object bn9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            bn9Var = pnb.b(property);
        } catch (Throwable th) {
            bn9Var = new bn9(th);
        }
        if (bn9Var instanceof bn9) {
            bn9Var = null;
        }
        Integer num = (Integer) bn9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
