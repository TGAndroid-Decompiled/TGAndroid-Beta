package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient pn4 a;

    public j1(pn4 pn4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = pn4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
