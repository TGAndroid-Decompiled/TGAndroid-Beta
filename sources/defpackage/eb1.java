package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class eb1 implements Runnable {
    public final byte a;
    public final mb1 b;

    public eb1(mb1 mb1Var, byte b) {
        this.a = b;
        this.b = mb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = 0.0f;
        mb1 mb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = mb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(mb1Var.d.getCameraSession());
                }
                pl.e3(new eb1(mb1Var, (byte) 5));
                return;
            case 1:
                float f2 = mb1Var.a0;
                if (mb1Var.P) {
                    f = 1.0f;
                }
                mb1Var.b0 = f;
                if (f2 != f) {
                    ValueAnimator valueAnimator = mb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(mb1Var.a0, mb1Var.b0);
                    mb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new fb1(mb1Var, (byte) 0));
                    mb1Var.Z.setDuration(Math.abs(mb1Var.a0 - mb1Var.b0) * 300.0f);
                    mb1Var.Z.setInterpolator(j63.f);
                    mb1Var.Z.start();
                    axa axaVar = mb1Var.c0;
                    if (axaVar != null) {
                        axaVar.d();
                    }
                    boolean z = mb1Var.P;
                    float f3 = mb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    axa axaVar2 = new axa(new zn4(f3 * 500.0f));
                    mb1Var.c0 = axaVar2;
                    axaVar2.b(new gb1(mb1Var, (byte) 0));
                    mb1Var.c0.m = new bxa(500.0f);
                    mb1Var.c0.m.a(1.0f);
                    mb1Var.c0.m.b(500.0f);
                    mb1Var.c0.h();
                    return;
                }
                return;
            case 2:
                if (!mb1Var.isFinishing()) {
                    mb1Var.T = null;
                    mb1Var.P = false;
                    mb1Var.f0.run();
                    if (!mb1Var.P) {
                        pl.f3(new eb1(mb1Var, (byte) 1), 500L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                CameraView cameraView2 = mb1Var.d;
                if (cameraView2 != null) {
                    mb1Var.h0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 4:
                mb1Var.finishFragment();
                return;
            case 5:
                lb1 lb1Var = mb1Var.O;
                if (lb1Var != null) {
                    lb1Var.v(mb1Var.T);
                }
                mb1Var.finishFragment();
                return;
            case 6:
                mb1Var.d0();
                return;
            case 7:
                mb1Var.W = new e59((byte) 0);
                Context context = a.b;
                ?? obj = new Object();
                obj.a = 256;
                mb1Var.X = new yf0(new kod(context, (x4f) obj));
                return;
            default:
                if (mb1Var.h.getTag() != null) {
                    mb1Var.h.setTag(null);
                    mb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(j63.f).start();
                    return;
                }
                return;
        }
    }
}
