package defpackage;

import org.telegram.ui.PhotoViewer;
public final class bs8 implements xp5 {
    public final PhotoViewer a;

    public bs8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        qz5 qz5Var = photoViewer.l5;
        if (qz5Var != null) {
            qz5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }
}
