package defpackage;
public abstract class qu {
    public static final int a;

    static {
        Object ov9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ov9Var = dxb.b(property);
        } catch (Throwable th) {
            ov9Var = new ov9(th);
        }
        if (ov9Var instanceof ov9) {
            ov9Var = null;
        }
        Integer num = (Integer) ov9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
