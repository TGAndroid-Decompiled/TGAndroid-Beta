package defpackage;
public final class pra {
    public static final pra b;
    public final hm4 a = new hm4((byte) 0);

    static {
        pra praVar = new pra();
        synchronized (pra.class) {
            b = praVar;
        }
    }
}
