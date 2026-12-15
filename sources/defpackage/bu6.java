package defpackage;

import org.telegram.messenger.MediaController;
public final class bu6 implements Runnable {
    public final MediaController a;

    public bu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        xa7 xa7Var = mediaController.v0;
        if (xa7Var == null) {
            return;
        }
        uf4.H(xa7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
