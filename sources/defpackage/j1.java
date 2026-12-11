package defpackage;

import java.util.concurrent.CancellationException;
public final class j1 extends CancellationException {
    public final transient vp4 a;

    public j1(vp4 vp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = vp4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
