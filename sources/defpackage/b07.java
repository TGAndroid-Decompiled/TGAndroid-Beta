package defpackage;

import org.telegram.messenger.MediaController;
public final class b07 implements Runnable {
    public final MediaController a;

    public b07(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        ug7 ug7Var = mediaController.y0;
        if (ug7Var == null) {
            return;
        }
        kj4.H(ug7Var.K1).d0(mediaController.y0.F0(), true, false);
    }
}
