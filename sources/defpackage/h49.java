package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class h49 implements Runnable {
    public final byte a;
    public final l49 b;

    public h49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                l49Var.g();
                l49Var.a.T(l49Var);
                return;
            case 1:
                tg0 tg0Var = l49Var.m0;
                if (tg0Var != null) {
                    tg0Var.d();
                    l49Var.m0 = null;
                }
                Bitmap bitmap = l49Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    l49Var.o0 = null;
                }
                l49Var.j0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    l49Var.m0 = new tg0(new bpg(context, (i5i) obj));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
                l49Var.n0 = new fx6((byte) 15);
                return;
            default:
                if (!l49Var.c0 && !l49Var.b0 && l49Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(l49Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ga8(l49Var, cameraView, (byte) 21));
                    l49Var.b = cameraView;
                    l49Var.addView(cameraView, 0, g2i.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
