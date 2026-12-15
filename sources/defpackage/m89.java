package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class m89 implements Runnable {
    public final byte a;
    public final p89 b;

    public m89(p89 p89Var, byte b) {
        this.a = b;
        this.b = p89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p89 p89Var = this.b;
        switch (b) {
            case 0:
                p89Var.g();
                p89Var.a.o(p89Var);
                return;
            case 1:
                jg0 jg0Var = p89Var.j0;
                if (jg0Var != null) {
                    jg0Var.d();
                    p89Var.j0 = null;
                }
                Bitmap bitmap = p89Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    p89Var.l0 = null;
                }
                p89Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    p89Var.j0 = new jg0(new hrd(context, (t7f) obj));
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
                p89Var.k0 = new nx8((byte) 3);
                return;
            default:
                if (!p89Var.W && !p89Var.V && p89Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(p89Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new se8(p89Var, cameraView, (byte) 18));
                    p89Var.b = cameraView;
                    p89Var.addView(cameraView, 0, l3f.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
