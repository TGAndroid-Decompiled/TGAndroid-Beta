package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class fb1 implements Runnable {
    public final byte a;
    public final nb1 b;

    public fb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = nb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(nb1Var.d.getCameraSession());
                }
                hm.c3(new fb1(nb1Var, (byte) 5));
                return;
            case 1:
                float f2 = nb1Var.a0;
                if (nb1Var.P) {
                    f = 1.0f;
                }
                nb1Var.b0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = nb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nb1Var.a0, nb1Var.b0);
                    nb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new gb1(nb1Var, (byte) 0));
                    nb1Var.Z.setDuration(Math.abs(nb1Var.a0 - nb1Var.b0) * 300.0f);
                    nb1Var.Z.setInterpolator(r53.f);
                    nb1Var.Z.start();
                    qsa qsaVar = nb1Var.c0;
                    if (qsaVar != null) {
                        qsaVar.d();
                    }
                    boolean z = nb1Var.P;
                    float f3 = nb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    qsa qsaVar2 = new qsa(new bm4(f3 * 500.0f));
                    nb1Var.c0 = qsaVar2;
                    qsaVar2.b(new hb1(nb1Var, (byte) 0));
                    nb1Var.c0.m = new rsa(500.0f);
                    nb1Var.c0.m.a(1.0f);
                    nb1Var.c0.m.b(500.0f);
                    nb1Var.c0.h();
                    return;
                }
                return;
            case 2:
                if (!nb1Var.isFinishing()) {
                    nb1Var.T = null;
                    nb1Var.P = false;
                    nb1Var.f0.run();
                    if (!nb1Var.P) {
                        hm.d3(new fb1(nb1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = nb1Var.d;
                if (cameraView2 != null) {
                    nb1Var.h0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                nb1Var.finishFragment();
                return;
            case 5:
                mb1 mb1Var = nb1Var.O;
                if (mb1Var != null) {
                    mb1Var.s(nb1Var.T);
                }
                nb1Var.finishFragment();
                return;
            case 6:
                nb1Var.d0();
                return;
            case 7:
                nb1Var.W = new a54((byte) 27);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                nb1Var.X = new ag0(new ljd(context, (zze) obj));
                return;
            default:
                if (nb1Var.h.getTag() != null) {
                    nb1Var.h.setTag(null);
                    nb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(r53.f).start();
                    return;
                }
                return;
        }
    }
}
