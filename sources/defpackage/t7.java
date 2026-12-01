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
                w7Var.U = null;
                w7Var.a = f;
                w7Var.invalidate();
                return;
            case 1:
                nh0 nh0Var = (nh0) obj;
                nh0Var.g = f;
                nh0Var.invalidateSelf();
                return;
            case 2:
                ry0 ry0Var = (ry0) obj;
                ry0Var.i = f;
                ry0Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.N2) {
                    iy1 iy1Var = chatActivityEnterView.F0;
                    if (iy1Var != null) {
                        iy1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    ho3 ho3Var = chatActivityEnterView.j1;
                    if (ho3Var != null) {
                        ho3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new en1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(q53.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                xn8 xn8Var = (xn8) obj;
                xn8Var.I.e();
                xn8Var.b = f;
                if (f <= 0.0f) {
                    xn8Var.H = -1;
                }
                xn8Var.c(true);
                xn8Var.f = false;
                if (xn8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    xn8Var.Q.run();
                    return;
                }
                return;
            case 5:
                l09 l09Var = (l09) obj;
                pwc pwcVar = l09Var.r;
                pwcVar.getClass();
                pwcVar.setLayerType(0, null);
                if (f == 0.0f) {
                    l09Var.b();
                    return;
                } else if (!l09Var.S) {
                    ValueAnimator valueAnimator = l09Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(l09Var.R, 1.0f);
                    l09Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    l09Var.Q.setInterpolator(q53.g);
                    l09Var.Q.addUpdateListener(new g09(l09Var, (byte) 0));
                    l09Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                v79 v79Var = (v79) obj;
                v79Var.G = f;
                v79Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                bsa bsaVar = (bsa) obj;
                bsaVar.w = f;
                colorMatrix.setSaturation(f);
                if (etb.I.o()) {
                    gl.h(colorMatrix, (1.0f - bsaVar.w) * (-0.3f));
                }
                bsaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                dwc dwcVar = (dwc) obj;
                if (dwcVar.s0 == animator) {
                    dwcVar.s0 = null;
                    dwcVar.S0(f);
                    dwcVar.x0.l(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                xn8 xn8Var = (xn8) this.c;
                xn8Var.f = true;
                xn8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
