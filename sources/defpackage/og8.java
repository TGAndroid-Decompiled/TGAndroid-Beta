package defpackage;

import org.telegram.ui.PhotoViewer;
public final class og8 implements Runnable {
    public final PhotoViewer a;

    public og8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        z77 z77Var = photoViewer.V4;
        if (z77Var == null) {
            return;
        }
        le4.I(z77Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
