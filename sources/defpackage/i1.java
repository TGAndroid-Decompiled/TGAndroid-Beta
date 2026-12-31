package defpackage;

import java.util.concurrent.CancellationException;
public final class i1 extends CancellationException {
    public final transient uo4 a;

    public i1(uo4 uo4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = uo4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
