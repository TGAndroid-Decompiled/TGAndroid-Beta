package defpackage;
public abstract class rt {
    public static final int a;

    static {
        Object ah9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ah9Var = lgb.b(property);
        } catch (Throwable th) {
            ah9Var = new ah9(th);
        }
        if (ah9Var instanceof ah9) {
            ah9Var = null;
        }
        Integer num = (Integer) ah9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
