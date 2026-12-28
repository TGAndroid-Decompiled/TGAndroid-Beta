package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class ki8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final ol8 c;

    public ki8(PhotoViewer photoViewer, ol8 ol8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = ol8Var;
    }

    @Override
    public final void run() {
        yoa yoaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        ol8 ol8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.l0.setImageBitmap(null);
                if (ol8Var != null && !nm.S1() && (yoaVar = ol8Var.m) != null) {
                    yoaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.b1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.I0();
                photoViewer.d1(ol8Var);
                MediaController.x().D0();
                if (photoViewer.F7 && !photoViewer.G7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof dz4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof uu6) {
                            ((uu6) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.r4 = null;
                jl8 jl8Var = photoViewer.i0;
                if (jl8Var != null) {
                    jl8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.d1(ol8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.F7 && !photoViewer.G7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof dz4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof uu6) {
                                ((uu6) obj2).g();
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
