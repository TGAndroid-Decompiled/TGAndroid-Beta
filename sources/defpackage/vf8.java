package defpackage;

import org.telegram.ui.PhotoViewer;
public final class vf8 implements ug5 {
    public final PhotoViewer a;

    public vf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        lq5 lq5Var = photoViewer.i5;
        if (lq5Var != null) {
            lq5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
