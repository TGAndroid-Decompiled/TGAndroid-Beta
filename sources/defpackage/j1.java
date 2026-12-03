package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient hp4 a;

    public j1(hp4 hp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = hp4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
