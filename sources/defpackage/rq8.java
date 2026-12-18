package defpackage;

import org.telegram.ui.PhotoViewer;
public final class rq8 implements Runnable {
    public final PhotoViewer a;

    public rq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        ug7 ug7Var = photoViewer.V4;
        if (ug7Var == null) {
            return;
        }
        kj4.H(ug7Var.K1).d0(photoViewer.V4.F0(), true, false);
    }
}
