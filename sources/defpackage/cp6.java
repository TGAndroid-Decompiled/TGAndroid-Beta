package defpackage;

import org.telegram.messenger.MediaController;
public final class cp6 implements Runnable {
    public final MediaController a;

    public cp6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        y57 y57Var = mediaController.v0;
        if (y57Var == null) {
            return;
        }
        tc4.H(y57Var.K1).c0(mediaController.v0.F0(), true, false);
    }
}
