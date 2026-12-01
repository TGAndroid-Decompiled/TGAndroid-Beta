package defpackage;

import org.telegram.messenger.MediaController;
public final class dr6 implements Runnable {
    public final MediaController a;

    public dr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        a87 a87Var = mediaController.v0;
        if (a87Var == null) {
            return;
        }
        vd4.H(a87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
