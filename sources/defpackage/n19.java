package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class n19 implements Runnable {
    public final byte a;
    public final q19 b;

    public n19(q19 q19Var, byte b) {
        this.a = b;
        this.b = q19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q19 q19Var = this.b;
        switch (b) {
            case 0:
                q19Var.g();
                q19Var.a.A(q19Var);
                return;
            case 1:
                af0 af0Var = q19Var.j0;
                if (af0Var != null) {
                    af0Var.d();
                    q19Var.j0 = null;
                }
                Bitmap bitmap = q19Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    q19Var.l0 = null;
                }
                q19Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    q19Var.j0 = new af0(new zid(context, (nze) obj));
                } catch (Throwable th) {
                    yc4.g(th, true);
                }
                q19Var.k0 = new jj3((byte) 29);
                return;
            default:
                if (!q19Var.W && !q19Var.V && q19Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(q19Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ka8(q19Var, cameraView, (byte) 17));
                    q19Var.b = cameraView;
                    q19Var.addView(cameraView, 0, que.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
