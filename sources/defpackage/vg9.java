package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class vg9 implements Runnable {
    public final byte a;
    public final zg9 b;

    public vg9(zg9 zg9Var, byte b) {
        this.a = b;
        this.b = zg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zg9 zg9Var = this.b;
        switch (b) {
            case 0:
                zg9Var.g();
                zg9Var.a.F0(zg9Var);
                return;
            case 1:
                sh0 sh0Var = zg9Var.m0;
                if (sh0Var != null) {
                    sh0Var.d();
                    zg9Var.m0 = null;
                }
                Bitmap bitmap = zg9Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    zg9Var.o0 = null;
                }
                zg9Var.j0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    zg9Var.m0 = new sh0(new knf(context, (t3h) obj));
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
                zg9Var.n0 = new kc5();
                return;
            default:
                if (!zg9Var.c0 && !zg9Var.b0 && zg9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(zg9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new il8(zg9Var, cameraView, (byte) 21));
                    zg9Var.b = cameraView;
                    zg9Var.addView(cameraView, 0, tzg.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
