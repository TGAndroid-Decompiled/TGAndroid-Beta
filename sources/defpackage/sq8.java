package defpackage;

import org.telegram.ui.PhotoViewer;
public final class sq8 implements zo5 {
    public final PhotoViewer a;

    public sq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        sy5 sy5Var = photoViewer.l5;
        if (sy5Var != null) {
            sy5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.K1(i);
        photoViewer.n5 = false;
    }
}
