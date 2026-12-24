package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ah9 implements Runnable {
    public final byte a;
    public final eh9 b;

    public ah9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                eh9Var.g();
                eh9Var.a.C(eh9Var);
                return;
            case 1:
                vh0 vh0Var = eh9Var.m0;
                if (vh0Var != null) {
                    vh0Var.d();
                    eh9Var.m0 = null;
                }
                Bitmap bitmap = eh9Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    eh9Var.o0 = null;
                }
                eh9Var.j0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    eh9Var.m0 = new vh0(new d4e(context, (nkf) obj));
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
                eh9Var.n0 = new eg9((byte) 0);
                return;
            default:
                if (!eh9Var.c0 && !eh9Var.b0 && eh9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(eh9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ol8(eh9Var, cameraView, (byte) 20));
                    eh9Var.b = cameraView;
                    eh9Var.addView(cameraView, 0, mgf.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
