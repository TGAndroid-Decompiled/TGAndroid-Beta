package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient fp4 a;

    public j1(fp4 fp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = fp4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
