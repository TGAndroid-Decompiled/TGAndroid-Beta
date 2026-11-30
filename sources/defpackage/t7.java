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
                dh0 dh0Var = (dh0) obj;
                dh0Var.g = f;
                dh0Var.invalidateSelf();
                return;
            case 2:
                gy0 gy0Var = (gy0) obj;
                gy0Var.i = f;
                gy0Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.N2) {
                    wx1 wx1Var = chatActivityEnterView.F0;
                    if (wx1Var != null) {
                        wx1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    ln3 ln3Var = chatActivityEnterView.j1;
                    if (ln3Var != null) {
                        ln3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new sm1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t43.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                hl8 hl8Var = (hl8) obj;
                hl8Var.I.e();
                hl8Var.b = f;
                if (f <= 0.0f) {
                    hl8Var.H = -1;
                }
                hl8Var.c(true);
                hl8Var.f = false;
                if (hl8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    hl8Var.Q.run();
                    return;
                }
                return;
            case 5:
                yx8 yx8Var = (yx8) obj;
                auc aucVar = yx8Var.r;
                aucVar.getClass();
                aucVar.setLayerType(0, null);
                if (f == 0.0f) {
                    yx8Var.b();
                    return;
                } else if (!yx8Var.S) {
                    ValueAnimator valueAnimator = yx8Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yx8Var.R, 1.0f);
                    yx8Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    yx8Var.Q.setInterpolator(t43.g);
                    yx8Var.Q.addUpdateListener(new tx8(yx8Var, (byte) 0));
                    yx8Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                m59 m59Var = (m59) obj;
                m59Var.G = f;
                m59Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                opa opaVar = (opa) obj;
                opaVar.w = f;
                colorMatrix.setSaturation(f);
                if (pqb.I.o()) {
                    gl.h(colorMatrix, (1.0f - opaVar.w) * (-0.3f));
                }
                opaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                otc otcVar = (otc) obj;
                if (otcVar.n0 == animator) {
                    otcVar.n0 = null;
                    otcVar.O0(f);
                    otcVar.s0.m(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                hl8 hl8Var = (hl8) this.c;
                hl8Var.f = true;
                hl8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
