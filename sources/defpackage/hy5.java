package defpackage;

import java.util.concurrent.CancellationException;
public interface hy5 extends oy2 {
    zh2 attachChild(ci2 ci2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    cda getChildren();

    lq3 invokeOnCompletion(tt4 tt4Var);

    lq3 invokeOnCompletion(boolean z, boolean z2, tt4 tt4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(dy2 dy2Var);

    boolean start();
}
