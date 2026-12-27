package defpackage;

import java.util.concurrent.CancellationException;
public final class i1 extends CancellationException {
    public final transient dv4 a;

    public i1(dv4 dv4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = dv4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
