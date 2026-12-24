package defpackage;

import org.telegram.ui.PhotoViewer;
public final class sl8 implements sk5 {
    public final PhotoViewer a;

    public sl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        iu5 iu5Var = photoViewer.i5;
        if (iu5Var != null) {
            iu5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.L1(i);
        photoViewer.k5 = false;
    }
}
