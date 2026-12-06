package defpackage;

import org.telegram.messenger.MediaController;
public final class ns6 implements Runnable {
    public final MediaController a;

    public ns6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        k97 k97Var = mediaController.v0;
        if (k97Var == null) {
            return;
        }
        df4.H(k97Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
