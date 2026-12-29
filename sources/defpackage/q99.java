package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class q99 implements Runnable {
    public final byte a;
    public final t99 b;

    public q99(t99 t99Var, byte b) {
        this.a = b;
        this.b = t99Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t99 t99Var = this.b;
        switch (b) {
            case 0:
                t99Var.g();
                t99Var.a.t0(t99Var);
                return;
            case 1:
                zg0 zg0Var = t99Var.m0;
                if (zg0Var != null) {
                    zg0Var.d();
                    t99Var.m0 = null;
                }
                Bitmap bitmap = t99Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    t99Var.o0 = null;
                }
                t99Var.j0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    t99Var.m0 = new zg0(new mhg(context, (uxh) obj));
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
                t99Var.n0 = new xa8((byte) 9);
                return;
            default:
                if (!t99Var.c0 && !t99Var.b0 && t99Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(t99Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ve8(t99Var, cameraView, (byte) 22));
                    t99Var.b = cameraView;
                    t99Var.addView(cameraView, 0, euh.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
