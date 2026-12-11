package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class nh8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final vk8 c;

    public nh8(PhotoViewer photoViewer, vk8 vk8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = vk8Var;
    }

    @Override
    public final void run() {
        qoa qoaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        vk8 vk8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (vk8Var != null && !am.R1() && (qoaVar = vk8Var.m) != null) {
                    qoaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(vk8Var);
                MediaController.y().E0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof lx4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof vt6) {
                            ((vt6) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                qk8 qk8Var = photoViewer.f0;
                if (qk8Var != null) {
                    qk8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(vk8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().E0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof lx4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof vt6) {
                                ((vt6) obj2).g();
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
