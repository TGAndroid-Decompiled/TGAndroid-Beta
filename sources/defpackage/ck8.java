package defpackage;

import org.telegram.ui.PhotoViewer;
public final class ck8 implements hk5 {
    public final PhotoViewer a;

    public ck8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        yt5 yt5Var = photoViewer.i5;
        if (yt5Var != null) {
            yt5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
