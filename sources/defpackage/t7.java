package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class t7 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Object c;

    public t7(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                w7 w7Var = (w7) obj;
                w7Var.a0 = null;
                w7Var.a = f;
                w7Var.invalidate();
                return;
            case 1:
                cj0 cj0Var = (cj0) obj;
                cj0Var.g = f;
                cj0Var.invalidateSelf();
                return;
            case 2:
                wz0 wz0Var = (wz0) obj;
                wz0Var.i = f;
                wz0Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    vy1 vy1Var = chatActivityEnterView.I0;
                    if (vy1Var != null) {
                        vy1Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    nq3 nq3Var = chatActivityEnterView.m1;
                    if (nq3Var != null) {
                        nq3Var.m();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new bo1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i63.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                lt8 lt8Var = (lt8) obj;
                lt8Var.L.e();
                lt8Var.b = f;
                if (f <= 0.0f) {
                    lt8Var.K = -1;
                }
                lt8Var.c(true);
                lt8Var.f = false;
                if (lt8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    lt8Var.T.run();
                    return;
                }
                return;
            case 5:
                b69 b69Var = (b69) obj;
                isf isfVar = b69Var.r;
                isfVar.getClass();
                isfVar.setLayerType(0, null);
                if (f == 0.0f) {
                    b69Var.b();
                    return;
                } else if (!b69Var.V) {
                    ValueAnimator valueAnimator = b69Var.T;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(b69Var.U, 1.0f);
                    b69Var.T = ofFloat2;
                    ofFloat2.setDuration(320L);
                    b69Var.T.setInterpolator(i63.g);
                    b69Var.T.addUpdateListener(new v59(b69Var, (byte) 1));
                    b69Var.T.start();
                    return;
                } else {
                    return;
                }
            case 6:
                ld9 ld9Var = (ld9) obj;
                ld9Var.J = f;
                ld9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                zwa zwaVar = (zwa) obj;
                zwaVar.w = f;
                colorMatrix.setSaturation(f);
                if (yle.I.o()) {
                    nm.h(colorMatrix, (1.0f - zwaVar.w) * (-0.3f));
                }
                zwaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                wrf wrfVar = (wrf) obj;
                if (wrfVar.v0 == animator) {
                    wrfVar.v0 = null;
                    wrfVar.c1(f);
                    wrfVar.A0.n(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                lt8 lt8Var = (lt8) this.c;
                lt8Var.f = true;
                lt8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
