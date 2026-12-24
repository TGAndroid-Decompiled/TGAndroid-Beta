package defpackage;

import java.util.concurrent.CancellationException;
public interface f26 extends yz2 {
    hj2 attachChild(kj2 kj2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    eja getChildren();

    hs3 invokeOnCompletion(aw4 aw4Var);

    hs3 invokeOnCompletion(boolean z, boolean z2, aw4 aw4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(nz2 nz2Var);

    boolean start();
}
