package defpackage;

import org.telegram.messenger.MediaController;
public final class st6 implements Runnable {
    public final MediaController a;

    public st6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        pa7 pa7Var = mediaController.v0;
        if (pa7Var == null) {
            return;
        }
        hf4.H(pa7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
