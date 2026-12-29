package defpackage;

import java.util.concurrent.CancellationException;
public interface i26 extends hz2 {
    si2 attachChild(vi2 vi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    cia getChildren();

    us3 invokeOnCompletion(xw4 xw4Var);

    us3 invokeOnCompletion(boolean z, boolean z2, xw4 xw4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(wy2 wy2Var);

    boolean start();
}
