package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class me8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final sh8 c;

    public me8(PhotoViewer photoViewer, sh8 sh8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = sh8Var;
    }

    @Override
    public final void run() {
        sla slaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        sh8 sh8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i0.setImageBitmap(null);
                if (sh8Var != null && !gl.P1() && (slaVar = sh8Var.m) != null) {
                    slaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(sh8Var);
                MediaController.z().J0();
                if (photoViewer.B7 && !photoViewer.C7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof zv4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof rr6) {
                            ((rr6) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.o4 = null;
                nh8 nh8Var = photoViewer.f0;
                if (nh8Var != null) {
                    nh8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(sh8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.z().J0();
                    if (photoViewer.B7 && !photoViewer.C7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof zv4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof rr6) {
                                ((rr6) obj2).g();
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
