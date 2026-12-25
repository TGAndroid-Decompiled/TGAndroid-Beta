package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class fd1 implements Runnable {
    public final byte a;
    public final nd1 b;

    public fd1(nd1 nd1Var, byte b) {
        this.a = b;
        this.b = nd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        nd1 nd1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = nd1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(nd1Var.d.getCameraSession());
                }
                cn.g3(new fd1(nd1Var, (byte) 5));
                return;
            case 1:
                float f2 = nd1Var.d0;
                if (nd1Var.S) {
                    f = 1.0f;
                }
                nd1Var.e0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = nd1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nd1Var.d0, nd1Var.e0);
                    nd1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new gd1(nd1Var, (byte) 0));
                    nd1Var.c0.setDuration(Math.abs(nd1Var.d0 - nd1Var.e0) * 300.0f);
                    nd1Var.c0.setInterpolator(k93.f);
                    nd1Var.c0.start();
                    h8b h8bVar = nd1Var.f0;
                    if (h8bVar != null) {
                        h8bVar.d();
                    }
                    boolean z = nd1Var.S;
                    float f3 = nd1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    h8b h8bVar2 = new h8b(new rt4(f3 * 500.0f));
                    nd1Var.f0 = h8bVar2;
                    h8bVar2.b(new hd1(nd1Var, (byte) 0));
                    nd1Var.f0.m = new i8b(500.0f);
                    nd1Var.f0.m.a(1.0f);
                    nd1Var.f0.m.b(500.0f);
                    nd1Var.f0.h();
                    return;
                }
                return;
            case 2:
                if (!nd1Var.isFinishing()) {
                    nd1Var.W = null;
                    nd1Var.S = false;
                    nd1Var.i0.run();
                    if (!nd1Var.S) {
                        cn.h3(new fd1(nd1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = nd1Var.d;
                if (cameraView2 != null) {
                    nd1Var.o0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                nd1Var.finishFragment();
                return;
            case 5:
                md1 md1Var = nd1Var.R;
                if (md1Var != null) {
                    md1Var.C(nd1Var.W);
                }
                nd1Var.finishFragment();
                return;
            case 6:
                nd1Var.k0();
                return;
            case 7:
                nd1Var.Z = new ef9((byte) 0);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                nd1Var.a0 = new vh0(new u2e(context, (ejf) obj));
                return;
            default:
                if (nd1Var.h.getTag() != null) {
                    nd1Var.h.setTag(null);
                    nd1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(k93.f).start();
                    return;
                }
                return;
        }
    }
}
