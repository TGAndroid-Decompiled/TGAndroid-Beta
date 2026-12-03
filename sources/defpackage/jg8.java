package defpackage;

import org.telegram.ui.PhotoViewer;
public final class jg8 implements Runnable {
    public final PhotoViewer a;

    public jg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        s87 s87Var = photoViewer.S4;
        if (s87Var == null) {
            return;
        }
        pe4.H(s87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
