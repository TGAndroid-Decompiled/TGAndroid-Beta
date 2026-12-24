package defpackage;

import org.telegram.messenger.MediaController;
public final class hv6 implements Runnable {
    public final MediaController a;

    public hv6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        fc7 fc7Var = mediaController.v0;
        if (fc7Var == null) {
            return;
        }
        uf4.I(fc7Var.K1).e0(mediaController.v0.I0(), true, false);
    }
}
