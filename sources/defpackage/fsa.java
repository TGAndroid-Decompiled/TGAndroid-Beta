package defpackage;
public final class fsa {
    public static final fsa b;
    public final nz3 a = new nz3((byte) 4);

    static {
        fsa fsaVar = new fsa();
        synchronized (fsa.class) {
            b = fsaVar;
        }
    }
}
