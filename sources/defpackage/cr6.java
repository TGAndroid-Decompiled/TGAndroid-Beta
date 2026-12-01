package defpackage;

import org.telegram.messenger.MediaController;
public final class cr6 implements Runnable {
    public final MediaController a;

    public cr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        z77 z77Var = mediaController.v0;
        if (z77Var == null) {
            return;
        }
        ud4.H(z77Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
