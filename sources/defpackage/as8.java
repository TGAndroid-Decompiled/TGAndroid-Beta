package defpackage;

import org.telegram.ui.PhotoViewer;
public final class as8 implements Runnable {
    public final PhotoViewer a;

    public as8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        vh7 vh7Var = photoViewer.V4;
        if (vh7Var == null) {
            return;
        }
        hk4.I(vh7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
