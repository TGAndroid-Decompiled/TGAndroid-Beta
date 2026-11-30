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
                    on3 on3Var = chatActivityEnterView.j1;
                    if (on3Var != null) {
                        on3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new sm1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(v43.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                rm8 rm8Var = (rm8) obj;
                rm8Var.I.e();
                rm8Var.b = f;
                if (f <= 0.0f) {
                    rm8Var.H = -1;
                }
                rm8Var.c(true);
                rm8Var.f = false;
                if (rm8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    rm8Var.Q.run();
                    return;
                }
                return;
            case 5:
                hz8 hz8Var = (hz8) obj;
                lvc lvcVar = hz8Var.r;
                lvcVar.getClass();
                lvcVar.setLayerType(0, null);
                if (f == 0.0f) {
                    hz8Var.b();
                    return;
                } else if (!hz8Var.S) {
                    ValueAnimator valueAnimator = hz8Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hz8Var.R, 1.0f);
                    hz8Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    hz8Var.Q.setInterpolator(v43.g);
                    hz8Var.Q.addUpdateListener(new cz8(hz8Var, (byte) 0));
                    hz8Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                s69 s69Var = (s69) obj;
                s69Var.G = f;
                s69Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                wqa wqaVar = (wqa) obj;
                wqaVar.w = f;
                colorMatrix.setSaturation(f);
                if (xrb.I.o()) {
                    hl.h(colorMatrix, (1.0f - wqaVar.w) * (-0.3f));
                }
                wqaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                zuc zucVar = (zuc) obj;
                if (zucVar.s0 == animator) {
                    zucVar.s0 = null;
                    zucVar.R0(f);
                    zucVar.x0.m(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                rm8 rm8Var = (rm8) this.c;
                rm8Var.f = true;
                rm8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
