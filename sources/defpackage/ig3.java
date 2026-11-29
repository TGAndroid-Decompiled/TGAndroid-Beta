package defpackage;
public final class ig3 extends RuntimeException {
    public final transient sy2 a;

    public ig3(sy2 sy2Var) {
        this.a = sy2Var;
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
