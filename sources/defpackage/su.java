package defpackage;
public abstract class su {
    public static final int a;

    static {
        Object tu9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            tu9Var = mwb.b(property);
        } catch (Throwable th) {
            tu9Var = new tu9(th);
        }
        if (tu9Var instanceof tu9) {
            tu9Var = null;
        }
        Integer num = (Integer) tu9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
