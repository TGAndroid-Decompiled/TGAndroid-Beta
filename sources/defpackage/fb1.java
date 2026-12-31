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
                pm.h3(new fb1(nb1Var, (byte) 5));
                return;
            case 1:
                float f2 = nb1Var.d0;
                if (nb1Var.S) {
                    f = 1.0f;
                }
                nb1Var.e0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = nb1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nb1Var.d0, nb1Var.e0);
                    nb1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new gb1(nb1Var, (byte) 0));
                    nb1Var.c0.setDuration(Math.abs(nb1Var.d0 - nb1Var.e0) * 300.0f);
                    nb1Var.c0.setInterpolator(t43.f);
                    nb1Var.c0.start();
                    ata ataVar = nb1Var.f0;
                    if (ataVar != null) {
                        ataVar.d();
                    }
                    boolean z = nb1Var.S;
                    float f3 = nb1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    ata ataVar2 = new ata(new dn4(f3 * 500.0f));
                    nb1Var.f0 = ataVar2;
                    ataVar2.b(new hb1(nb1Var, (byte) 0));
                    nb1Var.f0.m = new bta(500.0f);
                    nb1Var.f0.m.a(1.0f);
                    nb1Var.f0.m.b(500.0f);
                    nb1Var.f0.h();
                    return;
                }
                return;
            case 2:
                if (!nb1Var.isFinishing()) {
                    nb1Var.W = null;
                    nb1Var.S = false;
                    nb1Var.i0.run();
                    if (!nb1Var.S) {
                        pm.i3(new fb1(nb1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = nb1Var.d;
                if (cameraView2 != null) {
                    nb1Var.o0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                nb1Var.finishFragment();
                return;
            case 5:
                mb1 mb1Var = nb1Var.R;
                if (mb1Var != null) {
                    mb1Var.C(nb1Var.W);
                }
                nb1Var.finishFragment();
                return;
            case 6:
                nb1Var.k0();
                return;
            case 7:
                nb1Var.Z = new fx6((byte) 15);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                nb1Var.a0 = new tg0(new bpg(context, (i5i) obj));
                return;
            default:
                if (nb1Var.h.getTag() != null) {
                    nb1Var.h.setTag(null);
                    nb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(t43.f).start();
                    return;
                }
                return;
        }
    }
}
