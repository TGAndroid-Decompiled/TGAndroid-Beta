package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class f79 implements Runnable {
    public final byte a;
    public final i79 b;

    public f79(i79 i79Var, byte b) {
        this.a = b;
        this.b = i79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i79 i79Var = this.b;
        switch (b) {
            case 0:
                i79Var.g();
                i79Var.a.F(i79Var);
                return;
            case 1:
                ig0 ig0Var = i79Var.j0;
                if (ig0Var != null) {
                    ig0Var.d();
                    i79Var.j0 = null;
                }
                Bitmap bitmap = i79Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    i79Var.l0 = null;
                }
                i79Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    i79Var.j0 = new ig0(new bpd(context, (m5f) obj));
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
                i79Var.k0 = new tf8((byte) 7);
                return;
            default:
                if (!i79Var.W && !i79Var.V && i79Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(i79Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ld8(i79Var, cameraView, (byte) 17));
                    i79Var.b = cameraView;
                    i79Var.addView(cameraView, 0, b1f.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
