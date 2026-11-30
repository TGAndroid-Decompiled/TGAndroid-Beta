package defpackage;

import org.telegram.ui.PhotoViewer;
public final class id8 implements te5 {
    public final PhotoViewer a;

    public id8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        lo5 lo5Var = photoViewer.i5;
        if (lo5Var != null) {
            lo5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
