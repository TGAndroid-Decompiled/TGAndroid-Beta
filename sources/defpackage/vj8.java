package defpackage;

import org.telegram.ui.PhotoViewer;
public final class vj8 implements Runnable {
    public final PhotoViewer a;

    public vj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        xa7 xa7Var = photoViewer.S4;
        if (xa7Var == null) {
            return;
        }
        uf4.H(xa7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
