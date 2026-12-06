package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class v7 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Object c;

    public v7(Object obj, float f, byte b) {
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
                y7 y7Var = (y7) obj;
                y7Var.U = null;
                y7Var.a = f;
                y7Var.invalidate();
                return;
            case 1:
                gi0 gi0Var = (gi0) obj;
                gi0Var.g = f;
                gi0Var.invalidateSelf();
                return;
            case 2:
                jz0 jz0Var = (jz0) obj;
                jz0Var.i = f;
                jz0Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.a7 = null;
                chatActivityEnterView.b7 = false;
                if (!chatActivityEnterView.N2) {
                    az1 az1Var = chatActivityEnterView.F0;
                    if (az1Var != null) {
                        az1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    ip3 ip3Var = chatActivityEnterView.j1;
                    if (ip3Var != null) {
                        ip3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new xn1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(n63.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                cq8 cq8Var = (cq8) obj;
                cq8Var.I.e();
                cq8Var.b = f;
                if (f <= 0.0f) {
                    cq8Var.H = -1;
                }
                cq8Var.c(true);
                cq8Var.f = false;
                if (cq8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    cq8Var.Q.run();
                    return;
                }
                return;
            case 5:
                s29 s29Var = (s29) obj;
                jzc jzcVar = s29Var.r;
                jzcVar.getClass();
                jzcVar.setLayerType(0, null);
                if (f == 0.0f) {
                    s29Var.b();
                    return;
                } else if (!s29Var.S) {
                    ValueAnimator valueAnimator = s29Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(s29Var.R, 1.0f);
                    s29Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    s29Var.Q.setInterpolator(n63.g);
                    s29Var.Q.addUpdateListener(new n29(s29Var, (byte) 0));
                    s29Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                fa9 fa9Var = (fa9) obj;
                fa9Var.G = f;
                fa9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                pua puaVar = (pua) obj;
                puaVar.w = f;
                colorMatrix.setSaturation(f);
                if (svb.I.o()) {
                    ul.h(colorMatrix, (1.0f - puaVar.w) * (-0.3f));
                }
                puaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                wyc wycVar = (wyc) obj;
                if (wycVar.s0 == animator) {
                    wycVar.s0 = null;
                    wycVar.S0(f);
                    wycVar.x0.l(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                cq8 cq8Var = (cq8) this.c;
                cq8Var.f = true;
                cq8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
