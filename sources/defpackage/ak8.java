package defpackage;

import org.telegram.ui.PhotoViewer;
public final class ak8 implements fk5 {
    public final PhotoViewer a;

    public ak8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        wt5 wt5Var = photoViewer.i5;
        if (wt5Var != null) {
            wt5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
