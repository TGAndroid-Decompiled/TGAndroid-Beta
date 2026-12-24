package defpackage;
public final class sh3 extends RuntimeException {
    public final transient a03 a;

    public sh3(a03 a03Var) {
        this.a = a03Var;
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
