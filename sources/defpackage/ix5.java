package defpackage;

import java.util.concurrent.CancellationException;
public interface ix5 extends vx2 {
    gh2 attachChild(jh2 jh2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    yba getChildren();

    rp3 invokeOnCompletion(ws4 ws4Var);

    rp3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(kx2 kx2Var);

    boolean start();
}
