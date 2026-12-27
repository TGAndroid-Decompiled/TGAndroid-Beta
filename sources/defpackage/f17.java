package defpackage;

import org.telegram.messenger.MediaController;
public final class f17 implements Runnable {
    public final MediaController a;

    public f17(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        vh7 vh7Var = mediaController.y0;
        if (vh7Var == null) {
            return;
        }
        hk4.I(vh7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
