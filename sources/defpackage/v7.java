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
                chatActivityEnterView.a7 = null;
                chatActivityEnterView.b7 = false;
                if (!chatActivityEnterView.N2) {
                    az1 az1Var = chatActivityEnterView.F0;
                    if (az1Var != null) {
                        az1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    kp3 kp3Var = chatActivityEnterView.j1;
                    if (kp3Var != null) {
                        kp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new zn1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(r63.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                xq8 xq8Var = (xq8) obj;
                xq8Var.I.e();
                xq8Var.b = f;
                if (f <= 0.0f) {
                    xq8Var.H = -1;
                }
                xq8Var.c(true);
                xq8Var.f = false;
                if (xq8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    xq8Var.Q.run();
                    return;
                }
                return;
            case 5:
                s39 s39Var = (s39) obj;
                tzc tzcVar = s39Var.r;
                tzcVar.getClass();
                tzcVar.setLayerType(0, null);
                if (f == 0.0f) {
                    s39Var.b();
                    return;
                } else if (!s39Var.S) {
                    ValueAnimator valueAnimator = s39Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(s39Var.R, 1.0f);
                    s39Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    s39Var.Q.setInterpolator(r63.g);
                    s39Var.Q.addUpdateListener(new n39(s39Var, (byte) 0));
                    s39Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                bb9 bb9Var = (bb9) obj;
                bb9Var.G = f;
                bb9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                gva gvaVar = (gva) obj;
                gvaVar.w = f;
                colorMatrix.setSaturation(f);
                if (jwb.I.o()) {
                    am.h(colorMatrix, (1.0f - gvaVar.w) * (-0.3f));
                }
                gvaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                hzc hzcVar = (hzc) obj;
                if (hzcVar.s0 == animator) {
                    hzcVar.s0 = null;
                    hzcVar.T0(f);
                    hzcVar.x0.l(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                xq8 xq8Var = (xq8) this.c;
                xq8Var.f = true;
                xq8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
