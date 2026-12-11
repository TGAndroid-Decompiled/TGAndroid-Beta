package defpackage;

import org.telegram.ui.PhotoViewer;
public final class vi8 implements hj5 {
    public final PhotoViewer a;

    public vi8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        ys5 ys5Var = photoViewer.i5;
        if (ys5Var != null) {
            ys5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
