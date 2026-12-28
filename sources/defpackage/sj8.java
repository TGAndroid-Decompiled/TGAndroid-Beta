package defpackage;

import org.telegram.ui.PhotoViewer;
public final class sj8 implements jk5 {
    public final PhotoViewer a;

    public sj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        au5 au5Var = photoViewer.l5;
        if (au5Var != null) {
            au5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }
}
