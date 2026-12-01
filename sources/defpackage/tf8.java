package defpackage;

import org.telegram.ui.PhotoViewer;
public final class tf8 implements Runnable {
    public final PhotoViewer a;

    public tf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        a87 a87Var = photoViewer.S4;
        if (a87Var == null) {
            return;
        }
        vd4.H(a87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
