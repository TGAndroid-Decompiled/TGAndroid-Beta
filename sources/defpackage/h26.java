package defpackage;

import java.util.concurrent.CancellationException;
public interface h26 extends fz2 {
    ri2 attachChild(ui2 ui2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    iga getChildren();

    ts3 invokeOnCompletion(ww4 ww4Var);

    ts3 invokeOnCompletion(boolean z, boolean z2, ww4 ww4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(uy2 uy2Var);

    boolean start();
}
