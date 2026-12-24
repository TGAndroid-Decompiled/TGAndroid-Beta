package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ha9 implements Runnable {
    public final byte a;
    public final ka9 b;

    public ha9(ka9 ka9Var, byte b) {
        this.a = b;
        this.b = ka9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ka9 ka9Var = this.b;
        switch (b) {
            case 0:
                ka9Var.g();
                ka9Var.a.s(ka9Var);
                return;
            case 1:
                jg0 jg0Var = ka9Var.j0;
                if (jg0Var != null) {
                    jg0Var.d();
                    ka9Var.j0 = null;
                }
                Bitmap bitmap = ka9Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    ka9Var.l0 = null;
                }
                ka9Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    ka9Var.j0 = new jg0(new pud(context, (cbf) obj));
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
                ka9Var.k0 = new wh8((byte) 4);
                return;
            default:
                if (!ka9Var.W && !ka9Var.V && ka9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(ka9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new if8(ka9Var, cameraView, (byte) 19));
                    ka9Var.b = cameraView;
                    ka9Var.addView(cameraView, 0, o6f.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
