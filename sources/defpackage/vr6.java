package defpackage;

import org.telegram.messenger.MediaController;
public final class vr6 implements Runnable {
    public final MediaController a;

    public vr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        s87 s87Var = mediaController.v0;
        if (s87Var == null) {
            return;
        }
        pe4.H(s87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
