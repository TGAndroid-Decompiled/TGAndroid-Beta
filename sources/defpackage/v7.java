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
                li0 li0Var = (li0) obj;
                li0Var.g = f;
                li0Var.invalidateSelf();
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
                    ez1 ez1Var = chatActivityEnterView.F0;
                    if (ez1Var != null) {
                        ez1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    lp3 lp3Var = chatActivityEnterView.j1;
                    if (lp3Var != null) {
                        lp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new co1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t63.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                hr8 hr8Var = (hr8) obj;
                hr8Var.I.e();
                hr8Var.b = f;
                if (f <= 0.0f) {
                    hr8Var.H = -1;
                }
                hr8Var.c(true);
                hr8Var.f = false;
                if (hr8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    hr8Var.Q.run();
                    return;
                }
                return;
            case 5:
                d49 d49Var = (d49) obj;
                b0d b0dVar = d49Var.r;
                b0dVar.getClass();
                b0dVar.setLayerType(0, null);
                if (f == 0.0f) {
                    d49Var.b();
                    return;
                } else if (!d49Var.S) {
                    ValueAnimator valueAnimator = d49Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(d49Var.R, 1.0f);
                    d49Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    d49Var.Q.setInterpolator(t63.g);
                    d49Var.Q.addUpdateListener(new y39(d49Var, (byte) 0));
                    d49Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                kb9 kb9Var = (kb9) obj;
                kb9Var.G = f;
                kb9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                mva mvaVar = (mva) obj;
                mvaVar.w = f;
                colorMatrix.setSaturation(f);
                if (nwb.I.o()) {
                    bm.h(colorMatrix, (1.0f - mvaVar.w) * (-0.3f));
                }
                mvaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                ozc ozcVar = (ozc) obj;
                if (ozcVar.s0 == animator) {
                    ozcVar.s0 = null;
                    ozcVar.S0(f);
                    ozcVar.x0.l(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                hr8 hr8Var = (hr8) this.c;
                hr8Var.f = true;
                hr8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
