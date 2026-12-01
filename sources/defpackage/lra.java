package defpackage;
public final class lra {
    public static final lra b;
    public final hm4 a = new hm4((byte) 0);

    static {
        lra lraVar = new lra();
        synchronized (lra.class) {
            b = lraVar;
        }
    }
}
