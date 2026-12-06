package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient rp4 a;

    public j1(rp4 rp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = rp4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
