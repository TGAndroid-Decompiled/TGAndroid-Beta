package defpackage;

import org.telegram.ui.PhotoViewer;
public final class fr8 implements Runnable {
    public final PhotoViewer a;

    public fr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        qh7 qh7Var = photoViewer.V4;
        if (qh7Var == null) {
            return;
        }
        mk4.I(qh7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
