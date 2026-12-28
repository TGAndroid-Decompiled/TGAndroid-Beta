package defpackage;

import java.util.concurrent.CancellationException;
public final class i1 extends CancellationException {
    public final transient fr4 a;

    public i1(fr4 fr4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = fr4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
