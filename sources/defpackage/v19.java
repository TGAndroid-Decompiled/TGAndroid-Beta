package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class v19 implements Runnable {
    public final byte a;
    public final y19 b;

    public v19(y19 y19Var, byte b) {
        this.a = b;
        this.b = y19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y19 y19Var = this.b;
        switch (b) {
            case 0:
                y19Var.g();
                y19Var.a.z(y19Var);
                return;
            case 1:
                ag0 ag0Var = y19Var.j0;
                if (ag0Var != null) {
                    ag0Var.d();
                    y19Var.j0 = null;
                }
                Bitmap bitmap = y19Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    y19Var.l0 = null;
                }
                y19Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    y19Var.j0 = new ag0(new ljd(context, (zze) obj));
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
                y19Var.k0 = new a54((byte) 27);
                return;
            default:
                if (!y19Var.W && !y19Var.V && y19Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(y19Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new va8(y19Var, cameraView, (byte) 17));
                    y19Var.b = cameraView;
                    y19Var.addView(cameraView, 0, dve.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
