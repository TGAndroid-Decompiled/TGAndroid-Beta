package defpackage;

import org.telegram.ui.PhotoViewer;
public final class ui8 implements Runnable {
    public final PhotoViewer a;

    public ui8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        ca7 ca7Var = photoViewer.S4;
        if (ca7Var == null) {
            return;
        }
        gf4.H(ca7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
