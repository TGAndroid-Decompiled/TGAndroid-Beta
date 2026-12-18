package defpackage;

import java.util.concurrent.CancellationException;
public final class i1 extends CancellationException {
    public final transient eu4 a;

    public i1(eu4 eu4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = eu4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
