package defpackage;

import org.telegram.messenger.MediaController;
public final class hs6 implements Runnable {
    public final MediaController a;

    public hs6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        e97 e97Var = mediaController.v0;
        if (e97Var == null) {
            return;
        }
        ze4.H(e97Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
