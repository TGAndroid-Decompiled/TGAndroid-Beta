package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class k89 implements Runnable {
    public final byte a;
    public final n89 b;

    public k89(n89 n89Var, byte b) {
        this.a = b;
        this.b = n89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n89 n89Var = this.b;
        switch (b) {
            case 0:
                n89Var.g();
                n89Var.a.o(n89Var);
                return;
            case 1:
                jg0 jg0Var = n89Var.j0;
                if (jg0Var != null) {
                    jg0Var.d();
                    n89Var.j0 = null;
                }
                Bitmap bitmap = n89Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    n89Var.l0 = null;
                }
                n89Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    n89Var.j0 = new jg0(new frd(context, (r7f) obj));
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
                n89Var.k0 = new lx8((byte) 3);
                return;
            default:
                if (!n89Var.W && !n89Var.V && n89Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(n89Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new qe8(n89Var, cameraView, (byte) 18));
                    n89Var.b = cameraView;
                    n89Var.addView(cameraView, 0, j3f.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
