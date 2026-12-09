package defpackage;
public final class jh3 extends RuntimeException {
    public final transient tz2 a;

    public jh3(tz2 tz2Var) {
        this.a = tz2Var;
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
