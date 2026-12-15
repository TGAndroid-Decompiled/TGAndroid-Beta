package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class ri8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final yl8 c;

    public ri8(PhotoViewer photoViewer, yl8 yl8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = yl8Var;
    }

    @Override
    public final void run() {
        cqa cqaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        yl8 yl8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (yl8Var != null && !bm.R1() && (cqaVar = yl8Var.m) != null) {
                    cqaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(yl8Var);
                MediaController.y().D0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof by4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof tu6) {
                            ((tu6) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                tl8 tl8Var = photoViewer.f0;
                if (tl8Var != null) {
                    tl8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(yl8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().D0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof by4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof tu6) {
                                ((tu6) obj2).g();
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
