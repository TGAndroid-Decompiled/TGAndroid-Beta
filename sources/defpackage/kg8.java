package defpackage;

import org.telegram.ui.PhotoViewer;
public final class kg8 implements Runnable {
    public final PhotoViewer a;

    public kg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        t87 t87Var = photoViewer.S4;
        if (t87Var == null) {
            return;
        }
        qe4.H(t87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
