package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;
public final class jx3 extends OrientationEventListener {
    public final byte a;
    public final Object b;

    public jx3(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onOrientationChanged(int i) {
        Activity activity;
        kh8 kh8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                px3 px3Var = (px3) obj;
                n7g n7gVar = px3Var.l1;
                if (px3Var.y1 != null && n7gVar.getVisibility() == 0 && (activity = px3Var.r1) != null && n7gVar.a0 && px3Var.F1) {
                    if (i >= 240 && i <= 300) {
                        px3Var.G1 = true;
                        return;
                    } else if (px3Var.G1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(px3Var.E1);
                            px3Var.F1 = false;
                            px3Var.G1 = false;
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
                if (photoViewer.Z3 != null && (kh8Var = photoViewer.C2) != null && kh8Var.getVisibility() == 0 && (activity2 = photoViewer.H) != null && (b = photoViewer.b4) != 0) {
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
