package defpackage;

import java.util.concurrent.CancellationException;
public interface r16 extends b03 {
    hj2 attachChild(kj2 kj2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    fha getChildren();

    ds3 invokeOnCompletion(sv4 sv4Var);

    ds3 invokeOnCompletion(boolean z, boolean z2, sv4 sv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(qz2 qz2Var);

    boolean start();
}
