package defpackage;
public final class hwa {
    public static final hwa b;
    public final xl4 a = new xl4((byte) 1);

    static {
        hwa hwaVar = new hwa();
        synchronized (hwa.class) {
            b = hwaVar;
        }
    }
}
