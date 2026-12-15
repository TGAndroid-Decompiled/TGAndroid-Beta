package defpackage;

import org.telegram.messenger.MediaController;
public final class gu6 implements Runnable {
    public final MediaController a;

    public gu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        db7 db7Var = mediaController.v0;
        if (db7Var == null) {
            return;
        }
        xf4.H(db7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
