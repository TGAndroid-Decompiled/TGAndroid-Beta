package defpackage;

import org.telegram.ui.PhotoViewer;
public final class fs8 implements Runnable {
    public final PhotoViewer a;

    public fs8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        fi7 fi7Var = photoViewer.V4;
        if (fi7Var == null) {
            return;
        }
        ok4.I(fi7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
