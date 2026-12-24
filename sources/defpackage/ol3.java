package defpackage;
public final class ol3 extends RuntimeException {
    public final transient k23 a;

    public ol3(k23 k23Var) {
        this.a = k23Var;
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
