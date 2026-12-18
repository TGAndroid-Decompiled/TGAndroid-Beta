package defpackage;
public abstract class st {
    public static final int a;

    static {
        Object cu9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            cu9Var = jvb.b(property);
        } catch (Throwable th) {
            cu9Var = new cu9(th);
        }
        if (cu9Var instanceof cu9) {
            cu9Var = null;
        }
        Integer num = (Integer) cu9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
