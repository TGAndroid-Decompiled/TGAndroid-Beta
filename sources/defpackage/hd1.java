package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class hd1 implements Runnable {
    public final byte a;
    public final pd1 b;

    public hd1(pd1 pd1Var, byte b) {
        this.a = b;
        this.b = pd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        pd1 pd1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = pd1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(pd1Var.d.getCameraSession());
                }
                cn.g3(new hd1(pd1Var, (byte) 5));
                return;
            case 1:
                float f2 = pd1Var.d0;
                if (pd1Var.S) {
                    f = 1.0f;
                }
                pd1Var.e0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = pd1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pd1Var.d0, pd1Var.e0);
                    pd1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new id1(pd1Var, (byte) 0));
                    pd1Var.c0.setDuration(Math.abs(pd1Var.d0 - pd1Var.e0) * 300.0f);
                    pd1Var.c0.setInterpolator(m93.f);
                    pd1Var.c0.start();
                    g9b g9bVar = pd1Var.f0;
                    if (g9bVar != null) {
                        g9bVar.d();
                    }
                    boolean z = pd1Var.S;
                    float f3 = pd1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    g9b g9bVar2 = new g9b(new tt4(f3 * 500.0f));
                    pd1Var.f0 = g9bVar2;
                    g9bVar2.b(new jd1(pd1Var, (byte) 0));
                    pd1Var.f0.m = new h9b(500.0f);
                    pd1Var.f0.m.a(1.0f);
                    pd1Var.f0.m.b(500.0f);
                    pd1Var.f0.h();
                    return;
                }
                return;
            case 2:
                if (!pd1Var.isFinishing()) {
                    pd1Var.W = null;
                    pd1Var.S = false;
                    pd1Var.i0.run();
                    if (!pd1Var.S) {
                        cn.h3(new hd1(pd1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = pd1Var.d;
                if (cameraView2 != null) {
                    pd1Var.o0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                pd1Var.finishFragment();
                return;
            case 5:
                od1 od1Var = pd1Var.R;
                if (od1Var != null) {
                    od1Var.C(pd1Var.W);
                }
                pd1Var.finishFragment();
                return;
            case 6:
                pd1Var.k0();
                return;
            case 7:
                pd1Var.Z = new eg9((byte) 0);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                pd1Var.a0 = new vh0(new d4e(context, (nkf) obj));
                return;
            default:
                if (pd1Var.h.getTag() != null) {
                    pd1Var.h.setTag(null);
                    pd1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(m93.f).start();
                    return;
                }
                return;
        }
    }
}
