package defpackage;

import java.util.concurrent.CancellationException;
public interface mz5 extends hz2 {
    mi2 attachChild(pi2 pi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    zea getChildren();

    gr3 invokeOnCompletion(vu4 vu4Var);

    gr3 invokeOnCompletion(boolean z, boolean z2, vu4 vu4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(wy2 wy2Var);

    boolean start();
}
