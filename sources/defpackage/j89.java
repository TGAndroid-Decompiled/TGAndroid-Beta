package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class j89 implements Runnable {
    public final byte a;
    public final m89 b;

    public j89(m89 m89Var, byte b) {
        this.a = b;
        this.b = m89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m89 m89Var = this.b;
        switch (b) {
            case 0:
                m89Var.g();
                m89Var.a.b(m89Var);
                return;
            case 1:
                jg0 jg0Var = m89Var.j0;
                if (jg0Var != null) {
                    jg0Var.d();
                    m89Var.j0 = null;
                }
                Bitmap bitmap = m89Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    m89Var.l0 = null;
                }
                m89Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    m89Var.j0 = new jg0(new drd(context, (p7f) obj));
                } catch (Throwable th) {
                    bg4.g(th, true);
                }
                m89Var.k0 = new kx8((byte) 3);
                return;
            default:
                if (!m89Var.W && !m89Var.V && m89Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(m89Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new pe8(m89Var, cameraView, (byte) 18));
                    m89Var.b = cameraView;
                    m89Var.addView(cameraView, 0, h3f.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
