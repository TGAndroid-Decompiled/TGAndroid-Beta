package defpackage;

import org.telegram.ui.PhotoViewer;
public final class kl8 implements lk5 {
    public final PhotoViewer a;

    public kl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        cu5 cu5Var = photoViewer.l5;
        if (cu5Var != null) {
            cu5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }
}
