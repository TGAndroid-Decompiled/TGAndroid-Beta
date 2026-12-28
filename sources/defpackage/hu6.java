package defpackage;

import org.telegram.messenger.MediaController;
public final class hu6 implements Runnable {
    public final MediaController a;

    public hu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        xa7 xa7Var = mediaController.y0;
        if (xa7Var == null) {
            return;
        }
        og4.I(xa7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
