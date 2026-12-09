package defpackage;

import org.telegram.ui.PhotoViewer;
public final class dj8 implements Runnable {
    public final PhotoViewer a;

    public dj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        pa7 pa7Var = photoViewer.S4;
        if (pa7Var == null) {
            return;
        }
        hf4.H(pa7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
