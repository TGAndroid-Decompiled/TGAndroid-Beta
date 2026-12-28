package defpackage;
public final class rlg {
    public static final rlg b = new rlg(new qlg("Failure occurred while trying to finish a future.", (byte) 0));
    public static final rlg c = new rlg(new qlg("Failure.exception is unexpectedly null.", (byte) 1));
    public final Throwable a;

    public rlg(Throwable th) {
        th.getClass();
        this.a = th;
    }
}
