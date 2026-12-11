package defpackage;
public final class ih3 extends RuntimeException {
    public final transient qz2 a;

    public ih3(qz2 qz2Var) {
        this.a = qz2Var;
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
