package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class ej8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public ej8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                this.b.F1(false, 0, 0, true, false, false);
                return;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.i2();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                this.b.F1(false, 0, 0, false, false, false);
                return;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.f9;
                photoViewer.A(false, false);
                b32 b32Var = photoViewer.b2;
                if (b32Var != null) {
                    b32Var.W(true);
                }
                e eVar = photoViewer.l4;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.f9;
                photoViewer.t7 = null;
                return;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.f9;
                photoViewer.A(true, false);
                return;
            default:
                Drawable[] drawableArr7 = PhotoViewer.f9;
                photoViewer.F2();
                return;
        }
    }
}
