package defpackage;
public abstract class cu {
    public static final int a;

    static {
        Object bo9Var;
        int i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            bo9Var = pnb.b(property);
        } catch (Throwable th) {
            bo9Var = new bo9(th);
        }
        if (bo9Var instanceof bo9) {
            bo9Var = null;
        }
        Integer num = (Integer) bo9Var;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 2097152;
        }
        a = i;
    }
}
