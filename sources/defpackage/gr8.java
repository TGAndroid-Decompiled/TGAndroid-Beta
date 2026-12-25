package defpackage;

import org.telegram.ui.PhotoViewer;
public final class gr8 implements cq5 {
    public final PhotoViewer a;

    public gr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        vz5 vz5Var = photoViewer.l5;
        if (vz5Var != null) {
            vz5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }
}
