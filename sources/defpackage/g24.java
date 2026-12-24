package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;
public final class g24 extends OrientationEventListener {
    public final byte a;
    public final Object b;

    public g24(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onOrientationChanged(int i) {
        Activity activity;
        bt8 bt8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                n24 n24Var = (n24) obj;
                kmd kmdVar = n24Var.l1;
                if (n24Var.y1 != null && kmdVar.getVisibility() == 0 && (activity = n24Var.r1) != null && kmdVar.a0 && n24Var.F1) {
                    if (i >= 240 && i <= 300) {
                        n24Var.G1 = true;
                        return;
                    } else if (n24Var.G1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(n24Var.E1);
                            n24Var.F1 = false;
                            n24Var.G1 = false;
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.Z3 != null && (bt8Var = photoViewer.C2) != null && bt8Var.getVisibility() == 0 && (activity2 = photoViewer.H) != null && (b = photoViewer.b4) != 0) {
                    if (b == 1) {
                        if (i >= 240 && i <= 300) {
                            photoViewer.c4 = true;
                            return;
                        } else if (photoViewer.c4 && i > 0) {
                            if (i >= 330 || i <= 30) {
                                activity2.setRequestedOrientation(photoViewer.a4);
                                photoViewer.b4 = (byte) 0;
                                photoViewer.c4 = false;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    } else if (i > 0 && (i >= 330 || i <= 30)) {
                        photoViewer.c4 = true;
                        return;
                    } else if (photoViewer.c4 && i >= 240 && i <= 300) {
                        activity2.setRequestedOrientation(photoViewer.a4);
                        photoViewer.b4 = (byte) 0;
                        photoViewer.c4 = false;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
