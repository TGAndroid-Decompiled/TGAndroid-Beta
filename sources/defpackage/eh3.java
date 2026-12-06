package defpackage;
public final class eh3 extends RuntimeException {
    public final transient oz2 a;

    public eh3(oz2 oz2Var) {
        this.a = oz2Var;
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
