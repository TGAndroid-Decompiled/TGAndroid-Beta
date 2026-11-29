package defpackage;

import org.telegram.ui.PhotoViewer;
public final class sd8 implements of5 {
    public final PhotoViewer a;

    public sd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        hp5 hp5Var = photoViewer.i5;
        if (hp5Var != null) {
            hp5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
