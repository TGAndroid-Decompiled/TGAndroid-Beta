package defpackage;

import org.telegram.ui.PhotoViewer;
public final class lg8 implements qh5 {
    public final PhotoViewer a;

    public lg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        hr5 hr5Var = photoViewer.i5;
        if (hr5Var != null) {
            hr5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
