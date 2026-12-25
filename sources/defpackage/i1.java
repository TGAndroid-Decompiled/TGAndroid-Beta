package defpackage;

import java.util.concurrent.CancellationException;
public final class i1 extends CancellationException {
    public final transient hv4 a;

    public i1(hv4 hv4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = hv4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
