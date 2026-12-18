package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ic1 implements Runnable {
    public final byte a;
    public final qc1 b;

    public ic1(qc1 qc1Var, byte b) {
        this.a = b;
        this.b = qc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        qc1 qc1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = qc1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(qc1Var.d.getCameraSession());
                }
                cm.f3(new ic1(qc1Var, (byte) 5));
                return;
            case 1:
                float f2 = qc1Var.d0;
                if (qc1Var.S) {
                    f = 1.0f;
                }
                qc1Var.e0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = qc1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(qc1Var.d0, qc1Var.e0);
                    qc1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new jc1(qc1Var, (byte) 0));
                    qc1Var.c0.setDuration(Math.abs(qc1Var.d0 - qc1Var.e0) * 300.0f);
                    qc1Var.c0.setInterpolator(i83.f);
                    qc1Var.c0.start();
                    j7b j7bVar = qc1Var.f0;
                    if (j7bVar != null) {
                        j7bVar.d();
                    }
                    boolean z = qc1Var.S;
                    float f3 = qc1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    j7b j7bVar2 = new j7b(new ns4(f3 * 500.0f));
                    qc1Var.f0 = j7bVar2;
                    j7bVar2.b(new kc1(qc1Var, (byte) 0));
                    qc1Var.f0.m = new k7b(500.0f);
                    qc1Var.f0.m.a(1.0f);
                    qc1Var.f0.m.b(500.0f);
                    qc1Var.f0.h();
                    return;
                }
                return;
            case 2:
                if (!qc1Var.isFinishing()) {
                    qc1Var.W = null;
                    qc1Var.S = false;
                    qc1Var.i0.run();
                    if (!qc1Var.S) {
                        cm.g3(new ic1(qc1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = qc1Var.d;
                if (cameraView2 != null) {
                    qc1Var.o0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                qc1Var.finishFragment();
                return;
            case 5:
                pc1 pc1Var = qc1Var.R;
                if (pc1Var != null) {
                    pc1Var.C(qc1Var.W);
                }
                qc1Var.finishFragment();
                return;
            case 6:
                qc1Var.k0();
                return;
            case 7:
                qc1Var.Z = new kf8((byte) 10);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                qc1Var.a0 = new ug0(new p1e(context, (aif) obj));
                return;
            default:
                if (qc1Var.h.getTag() != null) {
                    qc1Var.h.setTag(null);
                    qc1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(i83.f).start();
                    return;
                }
                return;
        }
    }
}
