package defpackage;
public final class tg3 extends RuntimeException {
    public final transient ux2 a;

    public tg3(ux2 ux2Var) {
        this.a = ux2Var;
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
