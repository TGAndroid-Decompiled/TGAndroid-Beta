package defpackage;

import java.util.concurrent.CancellationException;
public final class i1 extends CancellationException {
    public final transient gr4 a;

    public i1(gr4 gr4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = gr4Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
