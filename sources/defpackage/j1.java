package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient pp4 a;

    public j1(pp4 pp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = pp4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
