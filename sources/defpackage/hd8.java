package defpackage;

import org.telegram.ui.PhotoViewer;
public final class hd8 implements Runnable {
    public final PhotoViewer a;

    public hd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        y57 y57Var = photoViewer.S4;
        if (y57Var == null) {
            return;
        }
        tc4.H(y57Var.K1).c0(photoViewer.S4.F0(), true, false);
    }
}
