package defpackage;
public final class esa {
    public static final esa b;
    public final nz3 a = new nz3((byte) 4);

    static {
        esa esaVar = new esa();
        synchronized (esa.class) {
            b = esaVar;
        }
    }
}
