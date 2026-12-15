package defpackage;

import org.telegram.messenger.MediaController;
public final class du6 implements Runnable {
    public final MediaController a;

    public du6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        ab7 ab7Var = mediaController.v0;
        if (ab7Var == null) {
            return;
        }
        wf4.H(ab7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
