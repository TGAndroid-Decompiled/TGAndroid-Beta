package defpackage;
public final class mf3 extends RuntimeException {
    public final transient xx2 a;

    public mf3(xx2 xx2Var) {
        this.a = xx2Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override
    public final String getLocalizedMessage() {
        return this.a.toString();
    }
}
