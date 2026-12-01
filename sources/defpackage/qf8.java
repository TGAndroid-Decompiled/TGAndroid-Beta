package defpackage;

import org.telegram.ui.PhotoViewer;
public final class qf8 implements Runnable {
    public final PhotoViewer a;

    public qf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        z77 z77Var = photoViewer.S4;
        if (z77Var == null) {
            return;
        }
        ud4.H(z77Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
