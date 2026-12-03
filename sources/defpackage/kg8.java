package defpackage;

import org.telegram.ui.PhotoViewer;
public final class kg8 implements oh5 {
    public final PhotoViewer a;

    public kg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        fr5 fr5Var = photoViewer.i5;
        if (fr5Var != null) {
            fr5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
