package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient kq4 a;

    public j1(kq4 kq4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = kq4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
