package defpackage;

import org.telegram.ui.PhotoViewer;
public final class jl8 implements Runnable {
    public final PhotoViewer a;

    public jl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        dc7 dc7Var = photoViewer.V4;
        if (dc7Var == null) {
            return;
        }
        pg4.I(dc7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
