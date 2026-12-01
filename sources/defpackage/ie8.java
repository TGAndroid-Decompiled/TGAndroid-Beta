package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class ie8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final oh8 c;

    public ie8(PhotoViewer photoViewer, oh8 oh8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = oh8Var;
    }

    @Override
    public final void run() {
        pla plaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        oh8 oh8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i0.setImageBitmap(null);
                if (oh8Var != null && !gl.P1() && (plaVar = oh8Var.m) != null) {
                    plaVar.setImageBitmap(null);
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
                photoViewer.c1(oh8Var);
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
                jh8 jh8Var = photoViewer.f0;
                if (jh8Var != null) {
                    jh8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(oh8Var);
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
