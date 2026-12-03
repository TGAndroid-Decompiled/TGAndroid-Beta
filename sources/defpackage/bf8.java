package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class bf8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final hi8 c;

    public bf8(PhotoViewer photoViewer, hi8 hi8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = hi8Var;
    }

    @Override
    public final void run() {
        gma gmaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        hi8 hi8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i0.setImageBitmap(null);
                if (hi8Var != null && !ol.P1() && (gmaVar = hi8Var.m) != null) {
                    gmaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(hi8Var);
                MediaController.y().I0();
                if (photoViewer.B7 && !photoViewer.C7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof sw4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof ks6) {
                            ((ks6) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.o4 = null;
                ci8 ci8Var = photoViewer.f0;
                if (ci8Var != null) {
                    ci8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(hi8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().I0();
                    if (photoViewer.B7 && !photoViewer.C7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof sw4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof ks6) {
                                ((ks6) obj2).g();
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
