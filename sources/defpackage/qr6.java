package defpackage;

import org.telegram.messenger.MediaController;
public final class qr6 implements Runnable {
    public final MediaController a;

    public qr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        z77 z77Var = mediaController.y0;
        if (z77Var == null) {
            return;
        }
        le4.I(z77Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
