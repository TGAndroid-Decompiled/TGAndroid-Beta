package defpackage;
public abstract class su {
    public static final int a;

    static {
        Object tv9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            tv9Var = kxb.b(property);
        } catch (Throwable th) {
            tv9Var = new tv9(th);
        }
        if (tv9Var instanceof tv9) {
            tv9Var = null;
        }
        Integer num = (Integer) tv9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
