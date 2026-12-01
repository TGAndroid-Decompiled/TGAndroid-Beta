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
                    io3 io3Var = chatActivityEnterView.j1;
                    if (io3Var != null) {
                        io3Var.o();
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
                wn8 wn8Var = (wn8) obj;
                wn8Var.I.e();
                wn8Var.b = f;
                if (f <= 0.0f) {
                    wn8Var.H = -1;
                }
                wn8Var.c(true);
                wn8Var.f = false;
                if (wn8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    wn8Var.Q.run();
                    return;
                }
                return;
            case 5:
                k09 k09Var = (k09) obj;
                owc owcVar = k09Var.r;
                owcVar.getClass();
                owcVar.setLayerType(0, null);
                if (f == 0.0f) {
                    k09Var.b();
                    return;
                } else if (!k09Var.S) {
                    ValueAnimator valueAnimator = k09Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(k09Var.R, 1.0f);
                    k09Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    k09Var.Q.setInterpolator(q53.g);
                    k09Var.Q.addUpdateListener(new f09(k09Var, (byte) 0));
                    k09Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                u79 u79Var = (u79) obj;
                u79Var.G = f;
                u79Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                asa asaVar = (asa) obj;
                asaVar.w = f;
                colorMatrix.setSaturation(f);
                if (ctb.I.o()) {
                    gl.h(colorMatrix, (1.0f - asaVar.w) * (-0.3f));
                }
                asaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                cwc cwcVar = (cwc) obj;
                if (cwcVar.s0 == animator) {
                    cwcVar.s0 = null;
                    cwcVar.R0(f);
                    cwcVar.x0.l(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                wn8 wn8Var = (wn8) this.c;
                wn8Var.f = true;
                wn8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
