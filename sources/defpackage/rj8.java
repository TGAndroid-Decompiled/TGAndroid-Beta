package defpackage;

import org.telegram.ui.PhotoViewer;
public final class rj8 implements Runnable {
    public final PhotoViewer a;

    public rj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        xa7 xa7Var = photoViewer.V4;
        if (xa7Var == null) {
            return;
        }
        og4.I(xa7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
