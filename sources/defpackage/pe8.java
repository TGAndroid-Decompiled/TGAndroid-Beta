package defpackage;

import org.telegram.ui.PhotoViewer;
public final class pe8 implements Runnable {
    public final PhotoViewer a;

    public pe8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        a77 a77Var = photoViewer.S4;
        if (a77Var == null) {
            return;
        }
        zc4.H(a77Var.K1).c0(photoViewer.S4.F0(), true, false);
    }
}
