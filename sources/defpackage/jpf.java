package defpackage;
public final class jpf {
    public final Throwable a;

    static {
        new jpf(new j2("Failure occurred while trying to finish a future.", (byte) 5));
    }

    public jpf(Throwable th) {
        th.getClass();
        this.a = th;
    }
}
