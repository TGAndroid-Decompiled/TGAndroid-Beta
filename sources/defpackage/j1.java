package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient mo4 a;

    public j1(mo4 mo4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = mo4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
