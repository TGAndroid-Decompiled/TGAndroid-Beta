package defpackage;

import org.telegram.ui.PhotoViewer;
public final class rl8 implements Runnable {
    public final PhotoViewer a;

    public rl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        fc7 fc7Var = photoViewer.S4;
        if (fc7Var == null) {
            return;
        }
        uf4.I(fc7Var.K1).e0(photoViewer.S4.I0(), true, false);
    }
}
