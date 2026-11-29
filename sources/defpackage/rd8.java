package defpackage;

import org.telegram.ui.PhotoViewer;
public final class rd8 implements Runnable {
    public final PhotoViewer a;

    public rd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        s67 s67Var = photoViewer.S4;
        if (s67Var == null) {
            return;
        }
        ad4.G(s67Var.K1).b0(photoViewer.S4.F0(), true, false);
    }
}
