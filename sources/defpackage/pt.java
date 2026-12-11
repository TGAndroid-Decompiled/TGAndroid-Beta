package defpackage;
public abstract class pt {
    public static final int a;

    static {
        Object ul9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ul9Var = tlb.b(property);
        } catch (Throwable th) {
            ul9Var = new ul9(th);
        }
        if (ul9Var instanceof ul9) {
            ul9Var = null;
        }
        Integer num = (Integer) ul9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
