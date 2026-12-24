package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ob1 implements Runnable {
    public final byte a;
    public final wb1 b;

    public ob1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = wb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(wb1Var.d.getCameraSession());
                }
                bm.g3(new ob1(wb1Var, (byte) 5));
                return;
            case 1:
                float f2 = wb1Var.a0;
                if (wb1Var.P) {
                    f = 1.0f;
                }
                wb1Var.b0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = wb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(wb1Var.a0, wb1Var.b0);
                    wb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new pb1(wb1Var, (byte) 0));
                    wb1Var.Z.setDuration(Math.abs(wb1Var.a0 - wb1Var.b0) * 300.0f);
                    wb1Var.Z.setInterpolator(a73.f);
                    wb1Var.Z.start();
                    l1b l1bVar = wb1Var.c0;
                    if (l1bVar != null) {
                        l1bVar.d();
                    }
                    boolean z = wb1Var.P;
                    float f3 = wb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    l1b l1bVar2 = new l1b(new to4(f3 * 500.0f));
                    wb1Var.c0 = l1bVar2;
                    l1bVar2.b(new qb1(wb1Var, (byte) 0));
                    wb1Var.c0.m = new m1b(500.0f);
                    wb1Var.c0.m.a(1.0f);
                    wb1Var.c0.m.b(500.0f);
                    wb1Var.c0.h();
                    return;
                }
                return;
            case 2:
                if (!wb1Var.isFinishing()) {
                    wb1Var.T = null;
                    wb1Var.P = false;
                    wb1Var.f0.run();
                    if (!wb1Var.P) {
                        bm.h3(new ob1(wb1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = wb1Var.d;
                if (cameraView2 != null) {
                    wb1Var.h0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                wb1Var.finishFragment();
                return;
            case 5:
                vb1 vb1Var = wb1Var.O;
                if (vb1Var != null) {
                    vb1Var.x(wb1Var.T);
                }
                wb1Var.finishFragment();
                return;
            case 6:
                wb1Var.d0();
                return;
            case 7:
                wb1Var.W = new wh8((byte) 4);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                wb1Var.X = new jg0(new pud(context, (bbf) obj));
                return;
            default:
                if (wb1Var.h.getTag() != null) {
                    wb1Var.h.setTag(null);
                    wb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(a73.f).start();
                    return;
                }
                return;
        }
    }
}
