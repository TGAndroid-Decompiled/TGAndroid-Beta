package defpackage;
public abstract class pt {
    public static final int a;

    static {
        Object cm9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            cm9Var = ylb.b(property);
        } catch (Throwable th) {
            cm9Var = new cm9(th);
        }
        if (cm9Var instanceof cm9) {
            cm9Var = null;
        }
        Integer num = (Integer) cm9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
