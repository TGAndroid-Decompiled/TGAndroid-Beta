package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient iq4 a;

    public j1(iq4 iq4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = iq4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
