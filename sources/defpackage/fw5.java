package defpackage;

import java.util.concurrent.CancellationException;
public interface fw5 extends tx2 {
    fh2 attachChild(ih2 ih2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    saa getChildren();

    op3 invokeOnCompletion(rs4 rs4Var);

    op3 invokeOnCompletion(boolean z, boolean z2, rs4 rs4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(ix2 ix2Var);

    boolean start();
}
