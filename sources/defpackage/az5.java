package defpackage;

import java.util.concurrent.CancellationException;
public interface az5 extends hz2 {
    mi2 attachChild(pi2 pi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    rda getChildren();

    fr3 invokeOnCompletion(lu4 lu4Var);

    fr3 invokeOnCompletion(boolean z, boolean z2, lu4 lu4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(wy2 wy2Var);

    boolean start();
}
