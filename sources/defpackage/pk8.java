package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class pk8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public pk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.j9 = false;
                photoViewer.J0();
                return;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                photoViewer.H1.b(photoViewer.M2, photoViewer.N2, photoViewer.O2, photoViewer.S2, photoViewer.U2, photoViewer.R2, photoViewer.A1(true), photoViewer.A1(true), photoViewer.P2, photoViewer.Q2, 0.0f, 0.0f, photoViewer.T2);
                photoViewer.p2(0);
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.A(false, false);
                w22 w22Var = photoViewer.e2;
                if (w22Var != null) {
                    w22Var.W(true);
                }
                e eVar = photoViewer.o4;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.m9;
                photoViewer.A7 = null;
                return;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.m9;
                photoViewer.A(true, false);
                return;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer.P2();
                return;
            default:
                Drawable[] drawableArr7 = PhotoViewer.m9;
                photoViewer.G2();
                return;
        }
    }
}
