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
                mi0 mi0Var = (mi0) obj;
                mi0Var.g = f;
                mi0Var.invalidateSelf();
                return;
            case 2:
                oz0 oz0Var = (oz0) obj;
                oz0Var.i = f;
                oz0Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.Y6 = null;
                chatActivityEnterView.Z6 = false;
                if (!chatActivityEnterView.N2) {
                    az1 az1Var = chatActivityEnterView.F0;
                    if (az1Var != null) {
                        az1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    zp3 zp3Var = chatActivityEnterView.j1;
                    if (zp3Var != null) {
                        zp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new yn1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(f73.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                bs8 bs8Var = (bs8) obj;
                bs8Var.I.e();
                bs8Var.b = f;
                if (f <= 0.0f) {
                    bs8Var.H = -1;
                }
                bs8Var.c(true);
                bs8Var.f = false;
                if (bs8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    bs8Var.Q.run();
                    return;
                }
                return;
            case 5:
                y49 y49Var = (y49) obj;
                w1d w1dVar = y49Var.r;
                w1dVar.getClass();
                w1dVar.setLayerType(0, null);
                if (f == 0.0f) {
                    y49Var.b();
                    return;
                } else if (!y49Var.S) {
                    ValueAnimator valueAnimator = y49Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(y49Var.R, 1.0f);
                    y49Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    y49Var.Q.setInterpolator(f73.g);
                    y49Var.Q.addUpdateListener(new t49(y49Var, (byte) 0));
                    y49Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                gc9 gc9Var = (gc9) obj;
                gc9Var.G = f;
                gc9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                swa swaVar = (swa) obj;
                swaVar.w = f;
                colorMatrix.setSaturation(f);
                if (eyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - swaVar.w) * (-0.3f));
                }
                swaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                k1d k1dVar = (k1d) obj;
                if (k1dVar.s0 == animator) {
                    k1dVar.s0 = null;
                    k1dVar.T0(f);
                    k1dVar.x0.m(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                bs8 bs8Var = (bs8) this.c;
                bs8Var.f = true;
                bs8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
