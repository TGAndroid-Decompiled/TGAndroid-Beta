package defpackage;

import org.telegram.ui.PhotoViewer;
public final class rh8 implements Runnable {
    public final PhotoViewer a;

    public rh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        e97 e97Var = photoViewer.S4;
        if (e97Var == null) {
            return;
        }
        ze4.H(e97Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
