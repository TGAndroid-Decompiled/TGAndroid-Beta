package defpackage;

import org.telegram.ui.PhotoViewer;
public final class uf8 implements vg5 {
    public final PhotoViewer a;

    public uf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        mq5 mq5Var = photoViewer.i5;
        if (mq5Var != null) {
            mq5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
