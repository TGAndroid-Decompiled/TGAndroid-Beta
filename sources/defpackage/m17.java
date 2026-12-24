package defpackage;

import org.telegram.messenger.MediaController;
public final class m17 implements Runnable {
    public final MediaController a;

    public m17(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        fi7 fi7Var = mediaController.y0;
        if (fi7Var == null) {
            return;
        }
        ok4.I(fi7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
