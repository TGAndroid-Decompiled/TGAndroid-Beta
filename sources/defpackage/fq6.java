package defpackage;

import org.telegram.messenger.MediaController;
public final class fq6 implements Runnable {
    public final MediaController a;

    public fq6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        a77 a77Var = mediaController.v0;
        if (a77Var == null) {
            return;
        }
        zc4.H(a77Var.K1).c0(mediaController.v0.F0(), true, false);
    }
}
