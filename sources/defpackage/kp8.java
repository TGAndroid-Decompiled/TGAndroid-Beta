package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class kp8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final qs8 c;

    public kp8(PhotoViewer photoViewer, qs8 qs8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = qs8Var;
    }

    @Override
    public final void run() {
        aya ayaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        qs8 qs8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.l0.setImageBitmap(null);
                if (qs8Var != null && !cm.R1() && (ayaVar = qs8Var.m) != null) {
                    ayaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.a1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(qs8Var);
                MediaController.x().D0();
                if (photoViewer.F7 && !photoViewer.G7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof f25)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof p07) {
                            ((p07) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.r4 = null;
                ls8 ls8Var = photoViewer.i0;
                if (ls8Var != null) {
                    ls8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.c1(qs8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.F7 && !photoViewer.G7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof f25)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof p07) {
                                ((p07) obj2).g();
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
