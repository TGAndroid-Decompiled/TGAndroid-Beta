package defpackage;
public final class uh3 extends RuntimeException {
    public final transient d03 a;

    public uh3(d03 d03Var) {
        this.a = d03Var;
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
