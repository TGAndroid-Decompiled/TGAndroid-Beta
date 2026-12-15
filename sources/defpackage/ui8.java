package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class ui8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final bm8 c;

    public ui8(PhotoViewer photoViewer, bm8 bm8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = bm8Var;
    }

    @Override
    public final void run() {
        fqa fqaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        bm8 bm8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (bm8Var != null && !bm.R1() && (fqaVar = bm8Var.m) != null) {
                    fqaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(bm8Var);
                MediaController.y().D0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof ey4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof wu6) {
                            ((wu6) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                wl8 wl8Var = photoViewer.f0;
                if (wl8Var != null) {
                    wl8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(bm8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().D0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof ey4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof wu6) {
                                ((wu6) obj2).g();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
