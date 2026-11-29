package defpackage;

import java.util.concurrent.CancellationException;
public interface ax5 extends qy2 {
    ei2 attachChild(hi2 hi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    yaa getChildren();

    lq3 invokeOnCompletion(ws4 ws4Var);

    lq3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(fy2 fy2Var);

    boolean start();
}
