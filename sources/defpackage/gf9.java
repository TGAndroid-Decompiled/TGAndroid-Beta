package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class gf9 implements Runnable {
    public final byte a;
    public final jf9 b;

    public gf9(jf9 jf9Var, byte b) {
        this.a = b;
        this.b = jf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jf9 jf9Var = this.b;
        switch (b) {
            case 0:
                jf9Var.g();
                jf9Var.a.K(jf9Var);
                return;
            case 1:
                ug0 ug0Var = jf9Var.m0;
                if (ug0Var != null) {
                    ug0Var.d();
                    jf9Var.m0 = null;
                }
                Bitmap bitmap = jf9Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    jf9Var.o0 = null;
                }
                jf9Var.j0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    jf9Var.m0 = new ug0(new p1e(context, (aif) obj));
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                jf9Var.n0 = new kf8((byte) 10);
                return;
            default:
                if (!jf9Var.c0 && !jf9Var.b0 && jf9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(jf9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new kk8(jf9Var, cameraView, (byte) 19));
                    jf9Var.b = cameraView;
                    jf9Var.addView(cameraView, 0, zdf.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
