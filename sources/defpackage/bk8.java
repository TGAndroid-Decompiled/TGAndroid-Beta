package defpackage;

import org.telegram.ui.PhotoViewer;
public final class bk8 implements Runnable {
    public final PhotoViewer a;

    public bk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        db7 db7Var = photoViewer.S4;
        if (db7Var == null) {
            return;
        }
        xf4.H(db7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
