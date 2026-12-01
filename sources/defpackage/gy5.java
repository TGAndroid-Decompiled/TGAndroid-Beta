package defpackage;

import java.util.concurrent.CancellationException;
public interface gy5 extends oy2 {
    zh2 attachChild(ci2 ci2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    dda getChildren();

    kq3 invokeOnCompletion(st4 st4Var);

    kq3 invokeOnCompletion(boolean z, boolean z2, st4 st4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(dy2 dy2Var);

    boolean start();
}
