package defpackage;
public final class ki3 extends RuntimeException {
    public final transient hz2 a;

    public ki3(hz2 hz2Var) {
        this.a = hz2Var;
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
