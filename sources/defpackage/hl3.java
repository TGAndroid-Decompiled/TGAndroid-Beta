package defpackage;
public final class hl3 extends RuntimeException {
    public final transient c23 a;

    public hl3(c23 c23Var) {
        this.a = c23Var;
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
