package defpackage;
public final class jf3 extends RuntimeException {
    public final transient vx2 a;

    public jf3(vx2 vx2Var) {
        this.a = vx2Var;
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
