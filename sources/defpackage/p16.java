package defpackage;

import java.util.concurrent.CancellationException;
public interface p16 extends b03 {
    hj2 attachChild(kj2 kj2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    cha getChildren();

    bs3 invokeOnCompletion(qv4 qv4Var);

    bs3 invokeOnCompletion(boolean z, boolean z2, qv4 qv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(qz2 qz2Var);

    boolean start();
}
