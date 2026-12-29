package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ub1 implements Runnable {
    public final byte a;
    public final cc1 b;

    public ub1(cc1 cc1Var, byte b) {
        this.a = b;
        this.b = cc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        cc1 cc1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = cc1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(cc1Var.d.getCameraSession());
                }
                nm.h3(new ub1(cc1Var, (byte) 5));
                return;
            case 1:
                float f2 = cc1Var.d0;
                if (cc1Var.S) {
                    f = 1.0f;
                }
                cc1Var.e0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = cc1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(cc1Var.d0, cc1Var.e0);
                    cc1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new vb1(cc1Var, (byte) 0));
                    cc1Var.c0.setDuration(Math.abs(cc1Var.d0 - cc1Var.e0) * 300.0f);
                    cc1Var.c0.setInterpolator(i63.f);
                    cc1Var.c0.start();
                    sza szaVar = cc1Var.f0;
                    if (szaVar != null) {
                        szaVar.d();
                    }
                    boolean z = cc1Var.S;
                    float f3 = cc1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    sza szaVar2 = new sza(new pp4(f3 * 500.0f));
                    cc1Var.f0 = szaVar2;
                    szaVar2.b(new wb1(cc1Var, (byte) 0));
                    cc1Var.f0.m = new tza(500.0f);
                    cc1Var.f0.m.a(1.0f);
                    cc1Var.f0.m.b(500.0f);
                    cc1Var.f0.h();
                    return;
                }
                return;
            case 2:
                if (!cc1Var.isFinishing()) {
                    cc1Var.W = null;
                    cc1Var.S = false;
                    cc1Var.i0.run();
                    if (!cc1Var.S) {
                        nm.i3(new ub1(cc1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = cc1Var.d;
                if (cameraView2 != null) {
                    cc1Var.p0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                cc1Var.finishFragment();
                return;
            case 5:
                bc1 bc1Var = cc1Var.R;
                if (bc1Var != null) {
                    bc1Var.D(cc1Var.W);
                }
                cc1Var.finishFragment();
                return;
            case 6:
                cc1Var.l0();
                return;
            case 7:
                cc1Var.Z = new xa8((byte) 9);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                cc1Var.a0 = new zg0(new mhg(context, (uxh) obj));
                return;
            default:
                if (cc1Var.h.getTag() != null) {
                    cc1Var.h.setTag(null);
                    cc1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(i63.f).start();
                    return;
                }
                return;
        }
    }
}
