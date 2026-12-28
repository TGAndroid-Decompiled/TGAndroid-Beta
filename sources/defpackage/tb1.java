package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class tb1 implements Runnable {
    public final byte a;
    public final bc1 b;

    public tb1(bc1 bc1Var, byte b) {
        this.a = b;
        this.b = bc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        bc1 bc1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = bc1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(bc1Var.d.getCameraSession());
                }
                nm.h3(new tb1(bc1Var, (byte) 5));
                return;
            case 1:
                float f2 = bc1Var.d0;
                if (bc1Var.S) {
                    f = 1.0f;
                }
                bc1Var.e0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = bc1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(bc1Var.d0, bc1Var.e0);
                    bc1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new ub1(bc1Var, (byte) 0));
                    bc1Var.c0.setDuration(Math.abs(bc1Var.d0 - bc1Var.e0) * 300.0f);
                    bc1Var.c0.setInterpolator(h63.f);
                    bc1Var.c0.start();
                    xxa xxaVar = bc1Var.f0;
                    if (xxaVar != null) {
                        xxaVar.d();
                    }
                    boolean z = bc1Var.S;
                    float f3 = bc1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    xxa xxaVar2 = new xxa(new op4(f3 * 500.0f));
                    bc1Var.f0 = xxaVar2;
                    xxaVar2.b(new vb1(bc1Var, (byte) 0));
                    bc1Var.f0.m = new yxa(500.0f);
                    bc1Var.f0.m.a(1.0f);
                    bc1Var.f0.m.b(500.0f);
                    bc1Var.f0.h();
                    return;
                }
                return;
            case 2:
                if (!bc1Var.isFinishing()) {
                    bc1Var.W = null;
                    bc1Var.S = false;
                    bc1Var.i0.run();
                    if (!bc1Var.S) {
                        nm.i3(new tb1(bc1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = bc1Var.d;
                if (cameraView2 != null) {
                    bc1Var.p0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                bc1Var.finishFragment();
                return;
            case 5:
                ac1 ac1Var = bc1Var.R;
                if (ac1Var != null) {
                    ac1Var.D(bc1Var.W);
                }
                bc1Var.finishFragment();
                return;
            case 6:
                bc1Var.l0();
                return;
            case 7:
                bc1Var.Z = new f98((byte) 9);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                bc1Var.a0 = new zg0(new sdg(context, (auh) obj));
                return;
            default:
                if (bc1Var.h.getTag() != null) {
                    bc1Var.h.setTag(null);
                    bc1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(h63.f).start();
                    return;
                }
                return;
        }
    }
}
