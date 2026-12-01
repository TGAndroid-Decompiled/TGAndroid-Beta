package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class u39 implements Runnable {
    public final byte a;
    public final x39 b;

    public u39(x39 x39Var, byte b) {
        this.a = b;
        this.b = x39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x39 x39Var = this.b;
        switch (b) {
            case 0:
                x39Var.g();
                x39Var.a.j(x39Var);
                return;
            case 1:
                kf0 kf0Var = x39Var.j0;
                if (kf0Var != null) {
                    kf0Var.d();
                    x39Var.j0 = null;
                }
                Bitmap bitmap = x39Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    x39Var.l0 = null;
                }
                x39Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    x39Var.j0 = new kf0(new rld(context, (f2f) obj));
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
                x39Var.k0 = new eo3((byte) 28);
                return;
            default:
                if (!x39Var.W && !x39Var.V && x39Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(x39Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new sc8(x39Var, cameraView, (byte) 17));
                    x39Var.b = cameraView;
                    x39Var.addView(cameraView, 0, rxe.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
