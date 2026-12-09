package defpackage;

import org.telegram.ui.PhotoViewer;
public final class ej8 implements ij5 {
    public final PhotoViewer a;

    public ej8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        zs5 zs5Var = photoViewer.i5;
        if (zs5Var != null) {
            zs5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
