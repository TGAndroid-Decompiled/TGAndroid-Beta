package defpackage;
public final class fg3 extends RuntimeException {
    public final transient qy2 a;

    public fg3(qy2 qy2Var) {
        this.a = qy2Var;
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
