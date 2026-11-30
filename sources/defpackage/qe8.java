package defpackage;

import org.telegram.ui.PhotoViewer;
public final class qe8 implements xf5 {
    public final PhotoViewer a;

    public qe8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        pp5 pp5Var = photoViewer.i5;
        if (pp5Var != null) {
            pp5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
