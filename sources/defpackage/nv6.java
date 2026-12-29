package defpackage;

import org.telegram.messenger.MediaController;
public final class nv6 implements Runnable {
    public final MediaController a;

    public nv6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        dc7 dc7Var = mediaController.y0;
        if (dc7Var == null) {
            return;
        }
        pg4.I(dc7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
