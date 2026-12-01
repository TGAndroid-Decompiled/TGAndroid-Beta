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
                tn8 tn8Var = (tn8) obj;
                tn8Var.I.e();
                tn8Var.b = f;
                if (f <= 0.0f) {
                    tn8Var.H = -1;
                }
                tn8Var.c(true);
                tn8Var.f = false;
                if (tn8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    tn8Var.Q.run();
                    return;
                }
                return;
            case 5:
                h09 h09Var = (h09) obj;
                lwc lwcVar = h09Var.r;
                lwcVar.getClass();
                lwcVar.setLayerType(0, null);
                if (f == 0.0f) {
                    h09Var.b();
                    return;
                } else if (!h09Var.S) {
                    ValueAnimator valueAnimator = h09Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(h09Var.R, 1.0f);
                    h09Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    h09Var.Q.setInterpolator(q53.g);
                    h09Var.Q.addUpdateListener(new c09(h09Var, (byte) 0));
                    h09Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                r79 r79Var = (r79) obj;
                r79Var.G = f;
                r79Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                xra xraVar = (xra) obj;
                xraVar.w = f;
                colorMatrix.setSaturation(f);
                if (zsb.I.o()) {
                    gl.h(colorMatrix, (1.0f - xraVar.w) * (-0.3f));
                }
                xraVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                zvc zvcVar = (zvc) obj;
                if (zvcVar.s0 == animator) {
                    zvcVar.s0 = null;
                    zvcVar.R0(f);
                    zvcVar.x0.l(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                tn8 tn8Var = (tn8) this.c;
                tn8Var.f = true;
                tn8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
