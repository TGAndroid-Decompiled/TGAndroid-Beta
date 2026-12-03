package defpackage;

import java.util.concurrent.CancellationException;
public interface cz5 extends iz2 {
    ni2 attachChild(qi2 qi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    sda getChildren();

    gr3 invokeOnCompletion(nu4 nu4Var);

    gr3 invokeOnCompletion(boolean z, boolean z2, nu4 nu4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(xy2 xy2Var);

    boolean start();
}
