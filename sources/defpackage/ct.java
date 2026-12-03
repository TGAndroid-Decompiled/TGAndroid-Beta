package defpackage;
public abstract class ct {
    public static final int a;

    static {
        Object qj9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            qj9Var = gjb.b(property);
        } catch (Throwable th) {
            qj9Var = new qj9(th);
        }
        if (qj9Var instanceof qj9) {
            qj9Var = null;
        }
        Integer num = (Integer) qj9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
