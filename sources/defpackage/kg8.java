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
        u87 u87Var = photoViewer.S4;
        if (u87Var == null) {
            return;
        }
        qe4.H(u87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
