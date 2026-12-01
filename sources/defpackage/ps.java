package defpackage;
public abstract class ps {
    public static final int a;

    static {
        Object bj9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            bj9Var = oib.b(property);
        } catch (Throwable th) {
            bj9Var = new bj9(th);
        }
        if (bj9Var instanceof bj9) {
            bj9Var = null;
        }
        Integer num = (Integer) bj9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
