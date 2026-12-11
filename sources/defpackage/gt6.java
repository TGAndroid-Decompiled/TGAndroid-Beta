package defpackage;

import org.telegram.messenger.MediaController;
public final class gt6 implements Runnable {
    public final MediaController a;

    public gt6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        ca7 ca7Var = mediaController.v0;
        if (ca7Var == null) {
            return;
        }
        gf4.H(ca7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
