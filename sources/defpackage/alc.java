package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class alc implements Runnable {
    public final byte a;
    public final dlc b;

    public alc(dlc dlcVar, byte b) {
        this.a = b;
        this.b = dlcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dlc dlcVar = this.b;
        switch (b) {
            case 0:
                dlcVar.h = 0.0f;
                km kmVar = dlcVar.b;
                if (kmVar != null) {
                    kmVar.u();
                    dlcVar.b = null;
                    return;
                }
                return;
            case 1:
                dlcVar.a = true;
                dlcVar.e = null;
                if (dlcVar.b != null) {
                    dlcVar.s = true;
                    PhotoViewer photoViewer = dlcVar.N.a;
                    Drawable[] drawableArr = PhotoViewer.e9;
                    if (photoViewer.u3) {
                        photoViewer.l2(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                dlcVar.a = true;
                dlcVar.e = null;
                if (dlcVar.b != null) {
                    dlcVar.s = true;
                    PhotoViewer photoViewer2 = dlcVar.N.a;
                    Drawable[] drawableArr2 = PhotoViewer.e9;
                    if (photoViewer2.u3) {
                        photoViewer2.l2(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
