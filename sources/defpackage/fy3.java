package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;
public final class fy3 extends OrientationEventListener {
    public final byte a;
    public final Object b;

    public fy3(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onOrientationChanged(int i) {
        Activity activity;
        om8 om8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ly3 ly3Var = (ly3) obj;
                tcd tcdVar = ly3Var.i1;
                if (ly3Var.v1 != null && tcdVar.getVisibility() == 0 && (activity = ly3Var.o1) != null && tcdVar.U && ly3Var.C1) {
                    if (i >= 240 && i <= 300) {
                        ly3Var.D1 = true;
                        return;
                    } else if (ly3Var.D1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(ly3Var.B1);
                            ly3Var.C1 = false;
                            ly3Var.D1 = false;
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
                if (photoViewer.W3 != null && (om8Var = photoViewer.z2) != null && om8Var.getVisibility() == 0 && (activity2 = photoViewer.E) != null && (b = photoViewer.Y3) != 0) {
                    if (b == 1) {
                        if (i >= 240 && i <= 300) {
                            photoViewer.Z3 = true;
                            return;
                        } else if (photoViewer.Z3 && i > 0) {
                            if (i >= 330 || i <= 30) {
                                activity2.setRequestedOrientation(photoViewer.X3);
                                photoViewer.Y3 = (byte) 0;
                                photoViewer.Z3 = false;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    } else if (i > 0 && (i >= 330 || i <= 30)) {
                        photoViewer.Z3 = true;
                        return;
                    } else if (photoViewer.Z3 && i >= 240 && i <= 300) {
                        activity2.setRequestedOrientation(photoViewer.X3);
                        photoViewer.Y3 = (byte) 0;
                        photoViewer.Z3 = false;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
