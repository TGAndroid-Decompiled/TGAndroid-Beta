package defpackage;
public final class rta {
    public static final rta b;
    public final ln4 a = new ln4((byte) 0);

    static {
        rta rtaVar = new rta();
        synchronized (rta.class) {
            b = rtaVar;
        }
    }
}
