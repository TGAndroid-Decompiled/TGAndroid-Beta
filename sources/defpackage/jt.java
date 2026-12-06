package defpackage;
public abstract class jt {
    public static final int a;

    static {
        Object il9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            il9Var = clb.b(property);
        } catch (Throwable th) {
            il9Var = new il9(th);
        }
        if (il9Var instanceof il9) {
            il9Var = null;
        }
        Integer num = (Integer) il9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
