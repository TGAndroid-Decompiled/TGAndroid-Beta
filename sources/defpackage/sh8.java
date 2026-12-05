package defpackage;

import org.telegram.ui.PhotoViewer;
public final class sh8 implements yh5 {
    public final PhotoViewer a;

    public sh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        or5 or5Var = photoViewer.i5;
        if (or5Var != null) {
            or5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
