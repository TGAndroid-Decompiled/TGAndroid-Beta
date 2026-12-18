package defpackage;
public final class jk3 extends RuntimeException {
    public final transient i13 a;

    public jk3(i13 i13Var) {
        this.a = i13Var;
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
