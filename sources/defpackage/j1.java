package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient no4 a;

    public j1(no4 no4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = no4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
