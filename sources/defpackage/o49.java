package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class o49 implements Runnable {
    public final byte a;
    public final t49 b;

    public o49(t49 t49Var, byte b) {
        this.a = b;
        this.b = t49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t49 t49Var = this.b;
        switch (b) {
            case 0:
                t49Var.g();
                t49Var.a.A(t49Var);
                return;
            case 1:
                xf0 xf0Var = t49Var.j0;
                if (xf0Var != null) {
                    xf0Var.d();
                    t49Var.j0 = null;
                }
                Bitmap bitmap = t49Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    t49Var.l0 = null;
                }
                t49Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    t49Var.j0 = new xf0(new umd(context, (g3f) obj));
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
                t49Var.k0 = new fw8();
                return;
            default:
                if (!t49Var.W && !t49Var.V && t49Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(t49Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ld8(t49Var, cameraView, (byte) 17));
                    t49Var.b = cameraView;
                    t49Var.addView(cameraView, 0, sye.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
