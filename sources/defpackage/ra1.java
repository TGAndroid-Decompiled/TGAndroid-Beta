package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ra1 implements Runnable {
    public final byte a;
    public final za1 b;

    public ra1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = za1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(za1Var.d.getCameraSession());
                }
                gl.d3(new ra1(za1Var, (byte) 5));
                return;
            case 1:
                float f2 = za1Var.a0;
                if (za1Var.P) {
                    f = 1.0f;
                }
                za1Var.b0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = za1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(za1Var.a0, za1Var.b0);
                    za1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new sa1(za1Var, (byte) 0));
                    za1Var.Z.setDuration(Math.abs(za1Var.a0 - za1Var.b0) * 300.0f);
                    za1Var.Z.setInterpolator(q53.f);
                    za1Var.Z.start();
                    tua tuaVar = za1Var.c0;
                    if (tuaVar != null) {
                        tuaVar.d();
                    }
                    boolean z = za1Var.P;
                    float f3 = za1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    tua tuaVar2 = new tua(new wm4(f3 * 500.0f));
                    za1Var.c0 = tuaVar2;
                    tuaVar2.b(new ta1(za1Var, (byte) 0));
                    za1Var.c0.m = new uua(500.0f);
                    za1Var.c0.m.a(1.0f);
                    za1Var.c0.m.b(500.0f);
                    za1Var.c0.h();
                    return;
                }
                return;
            case 2:
                if (!za1Var.isFinishing()) {
                    za1Var.T = null;
                    za1Var.P = false;
                    za1Var.f0.run();
                    if (!za1Var.P) {
                        gl.e3(new ra1(za1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = za1Var.d;
                if (cameraView2 != null) {
                    za1Var.g0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                za1Var.finishFragment();
                return;
            case 5:
                ya1 ya1Var = za1Var.O;
                if (ya1Var != null) {
                    ya1Var.v(za1Var.T);
                }
                za1Var.finishFragment();
                return;
            case 6:
                za1Var.c0();
                return;
            case 7:
                za1Var.W = new fo3((byte) 28);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                za1Var.X = new kf0(new uld(context, (i2f) obj));
                return;
            default:
                if (za1Var.h.getTag() != null) {
                    za1Var.h.setTag(null);
                    za1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(q53.f).start();
                    return;
                }
                return;
        }
    }
}
