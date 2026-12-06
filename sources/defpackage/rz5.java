package defpackage;

import java.util.concurrent.CancellationException;
public interface rz5 extends mz2 {
    ri2 attachChild(ui2 ui2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    kfa getChildren();

    lr3 invokeOnCompletion(av4 av4Var);

    lr3 invokeOnCompletion(boolean z, boolean z2, av4 av4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(bz2 bz2Var);

    boolean start();
}
