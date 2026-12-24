package defpackage;

import java.util.concurrent.CancellationException;
public interface h86 extends i23 {
    nl2 attachChild(ql2 ql2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    tqa getChildren();

    aw3 invokeOnCompletion(c15 c15Var);

    aw3 invokeOnCompletion(boolean z, boolean z2, c15 c15Var);

    boolean isActive();

    boolean isCancelled();

    Object join(x13 x13Var);

    boolean start();
}
