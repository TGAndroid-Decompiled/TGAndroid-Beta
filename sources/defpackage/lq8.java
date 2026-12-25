package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class lq8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public lq8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                this.b.G1(false, 0, 0, true, false, false);
                return;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.j2();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                this.b.G1(false, 0, 0, false, false, false);
                return;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.C(false, false);
                y42 y42Var = photoViewer.e2;
                if (y42Var != null) {
                    y42Var.V(true);
                }
                e eVar = photoViewer.o4;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                photoViewer.w7 = null;
                return;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer.C(true, false);
                return;
            default:
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer.G2();
                return;
        }
    }
}
