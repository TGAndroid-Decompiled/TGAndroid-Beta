package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class p79 implements Runnable {
    public final byte a;
    public final s79 b;

    public p79(s79 s79Var, byte b) {
        this.a = b;
        this.b = s79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s79 s79Var = this.b;
        switch (b) {
            case 0:
                s79Var.g();
                s79Var.a.N(s79Var);
                return;
            case 1:
                ig0 ig0Var = s79Var.j0;
                if (ig0Var != null) {
                    ig0Var.d();
                    s79Var.j0 = null;
                }
                Bitmap bitmap = s79Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    s79Var.l0 = null;
                }
                s79Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    s79Var.j0 = new ig0(new ipd(context, (v5f) obj));
                } catch (Throwable th) {
                    mf4.g(th, true);
                }
                s79Var.k0 = new wl8((byte) 4);
                return;
            default:
                if (!s79Var.W && !s79Var.V && s79Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(s79Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new gg8(s79Var, cameraView, (byte) 16));
                    s79Var.b = cameraView;
                    s79Var.addView(cameraView, 0, k1f.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
