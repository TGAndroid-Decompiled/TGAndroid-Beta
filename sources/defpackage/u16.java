package defpackage;

import java.util.concurrent.CancellationException;
public interface u16 extends b03 {
    hj2 attachChild(kj2 kj2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    iha getChildren();

    es3 invokeOnCompletion(vv4 vv4Var);

    es3 invokeOnCompletion(boolean z, boolean z2, vv4 vv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(qz2 qz2Var);

    boolean start();
}
