package defpackage;

import org.telegram.messenger.MediaController;
public final class eu6 implements Runnable {
    public final MediaController a;

    public eu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        bb7 bb7Var = mediaController.v0;
        if (bb7Var == null) {
            return;
        }
        xf4.H(bb7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
