package defpackage;
public abstract class qs {
    public static final int a;

    static {
        Object qg9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            qg9Var = bgb.b(property);
        } catch (Throwable th) {
            qg9Var = new qg9(th);
        }
        if (qg9Var instanceof qg9) {
            qg9Var = null;
        }
        Integer num = (Integer) qg9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
