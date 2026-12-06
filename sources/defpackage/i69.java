package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class i69 implements Runnable {
    public final byte a;
    public final m69 b;

    public i69(m69 m69Var, byte b) {
        this.a = b;
        this.b = m69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m69 m69Var = this.b;
        switch (b) {
            case 0:
                m69Var.g();
                m69Var.a.H(m69Var);
                return;
            case 1:
                dg0 dg0Var = m69Var.j0;
                if (dg0Var != null) {
                    dg0Var.d();
                    m69Var.j0 = null;
                }
                Bitmap bitmap = m69Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    m69Var.l0 = null;
                }
                m69Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    m69Var.j0 = new dg0(new pod(context, (b5f) obj));
                } catch (Throwable th) {
                    if4.g(th, true);
                }
                m69Var.k0 = new n59((byte) 0);
                return;
            default:
                if (!m69Var.W && !m69Var.V && m69Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(m69Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new bf8(m69Var, cameraView, (byte) 16));
                    m69Var.b = cameraView;
                    m69Var.addView(cameraView, 0, n0f.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
