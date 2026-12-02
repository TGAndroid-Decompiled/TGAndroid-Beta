package defpackage;

import org.telegram.ui.PhotoViewer;
public final class lg8 implements ph5 {
    public final PhotoViewer a;

    public lg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        gr5 gr5Var = photoViewer.i5;
        if (gr5Var != null) {
            gr5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
