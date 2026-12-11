package defpackage;

import java.util.concurrent.CancellationException;
public interface t06 extends oz2 {
    vi2 attachChild(yi2 yi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    xfa getChildren();

    nr3 invokeOnCompletion(dv4 dv4Var);

    nr3 invokeOnCompletion(boolean z, boolean z2, dv4 dv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(dz2 dz2Var);

    boolean start();
}
