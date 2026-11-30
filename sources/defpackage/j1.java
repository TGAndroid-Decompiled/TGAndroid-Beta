package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient kn4 a;

    public j1(kn4 kn4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = kn4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
