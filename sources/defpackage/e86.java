package defpackage;

import java.util.concurrent.CancellationException;
public interface e86 extends g23 {
    ll2 attachChild(ol2 ol2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    tpa getChildren();

    yv3 invokeOnCompletion(a15 a15Var);

    yv3 invokeOnCompletion(boolean z, boolean z2, a15 a15Var);

    boolean isActive();

    boolean isCancelled();

    Object join(v13 v13Var);

    boolean start();
}
