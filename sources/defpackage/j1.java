package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient lq4 a;

    public j1(lq4 lq4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = lq4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
