package defpackage;

import java.util.concurrent.CancellationException;
public interface s16 extends b03 {
    hj2 attachChild(kj2 kj2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    gha getChildren();

    es3 invokeOnCompletion(tv4 tv4Var);

    es3 invokeOnCompletion(boolean z, boolean z2, tv4 tv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(qz2 qz2Var);

    boolean start();
}
