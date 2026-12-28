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
                    uy1 uy1Var = chatActivityEnterView.I0;
                    if (uy1Var != null) {
                        uy1Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    mq3 mq3Var = chatActivityEnterView.m1;
                    if (mq3Var != null) {
                        mq3Var.l();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ao1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(h63.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                tr8 tr8Var = (tr8) obj;
                tr8Var.L.e();
                tr8Var.b = f;
                if (f <= 0.0f) {
                    tr8Var.K = -1;
                }
                tr8Var.c(true);
                tr8Var.f = false;
                if (tr8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    tr8Var.T.run();
                    return;
                }
                return;
            case 5:
                j49 j49Var = (j49) obj;
                oof oofVar = j49Var.r;
                oofVar.getClass();
                oofVar.setLayerType(0, null);
                if (f == 0.0f) {
                    j49Var.b();
                    return;
                } else if (!j49Var.V) {
                    ValueAnimator valueAnimator = j49Var.T;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(j49Var.U, 1.0f);
                    j49Var.T = ofFloat2;
                    ofFloat2.setDuration(320L);
                    j49Var.T.setInterpolator(h63.g);
                    j49Var.T.addUpdateListener(new d49(j49Var, (byte) 1));
                    j49Var.T.start();
                    return;
                } else {
                    return;
                }
            case 6:
                sb9 sb9Var = (sb9) obj;
                sb9Var.J = f;
                sb9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                eva evaVar = (eva) obj;
                evaVar.w = f;
                colorMatrix.setSaturation(f);
                if (aje.I.o()) {
                    nm.h(colorMatrix, (1.0f - evaVar.w) * (-0.3f));
                }
                evaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                cof cofVar = (cof) obj;
                if (cofVar.v0 == animator) {
                    cofVar.v0 = null;
                    cofVar.c1(f);
                    cofVar.A0.n(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                tr8 tr8Var = (tr8) this.c;
                tr8Var.f = true;
                tr8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
