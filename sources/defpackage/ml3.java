package defpackage;
public final class ml3 extends RuntimeException {
    public final transient i23 a;

    public ml3(i23 i23Var) {
        this.a = i23Var;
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
