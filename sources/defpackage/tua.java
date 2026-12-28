package defpackage;
public final class tua {
    public static final tua b;
    public final kj2 a = new kj2((byte) 1);

    static {
        tua tuaVar = new tua();
        synchronized (tua.class) {
            b = tuaVar;
        }
    }
}
