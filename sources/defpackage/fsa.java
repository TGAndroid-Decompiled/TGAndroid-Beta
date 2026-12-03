package defpackage;
public final class fsa {
    public static final fsa b;
    public final oz3 a = new oz3((byte) 4);

    static {
        fsa fsaVar = new fsa();
        synchronized (fsa.class) {
            b = fsaVar;
        }
    }
}
