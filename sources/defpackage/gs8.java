package defpackage;

import org.telegram.ui.PhotoViewer;
public final class gs8 implements gq5 {
    public final PhotoViewer a;

    public gs8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        zz5 zz5Var = photoViewer.l5;
        if (zz5Var != null) {
            zz5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }
}
