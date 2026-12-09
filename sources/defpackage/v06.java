package defpackage;

import java.util.concurrent.CancellationException;
public interface v06 extends rz2 {
    vi2 attachChild(yi2 yi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    fga getChildren();

    or3 invokeOnCompletion(fv4 fv4Var);

    or3 invokeOnCompletion(boolean z, boolean z2, fv4 fv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(gz2 gz2Var);

    boolean start();
}
