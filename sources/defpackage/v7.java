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
                y7Var.a0 = null;
                y7Var.a = f;
                y7Var.invalidate();
                return;
            case 1:
                yi0 yi0Var = (yi0) obj;
                yi0Var.g = f;
                yi0Var.invalidateSelf();
                return;
            case 2:
                c01 c01Var = (c01) obj;
                c01Var.i = f;
                c01Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    yz1 yz1Var = chatActivityEnterView.I0;
                    if (yz1Var != null) {
                        yz1Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    ns3 ns3Var = chatActivityEnterView.m1;
                    if (ns3Var != null) {
                        ns3Var.o();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new to1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i83.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                uy8 uy8Var = (uy8) obj;
                uy8Var.L.e();
                uy8Var.b = f;
                if (f <= 0.0f) {
                    uy8Var.K = -1;
                }
                uy8Var.c(true);
                uy8Var.f = false;
                if (uy8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    uy8Var.T.run();
                    return;
                }
                return;
            case 5:
                sb9 sb9Var = (sb9) obj;
                hcd hcdVar = sb9Var.r;
                hcdVar.getClass();
                hcdVar.setLayerType(0, null);
                if (f == 0.0f) {
                    sb9Var.b();
                    return;
                } else if (!sb9Var.V) {
                    ValueAnimator valueAnimator = sb9Var.T;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sb9Var.U, 1.0f);
                    sb9Var.T = ofFloat2;
                    ofFloat2.setDuration(320L);
                    sb9Var.T.setInterpolator(i83.g);
                    sb9Var.T.addUpdateListener(new nb9(sb9Var, (byte) 0));
                    sb9Var.T.start();
                    return;
                } else {
                    return;
                }
            case 6:
                ej9 ej9Var = (ej9) obj;
                ej9Var.J = f;
                ej9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                q4b q4bVar = (q4b) obj;
                q4bVar.w = f;
                colorMatrix.setSaturation(f);
                if (j6c.I.o()) {
                    cm.h(colorMatrix, (1.0f - q4bVar.w) * (-0.3f));
                }
                q4bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                vbd vbdVar = (vbd) obj;
                if (vbdVar.v0 == animator) {
                    vbdVar.v0 = null;
                    vbdVar.a1(f);
                    vbdVar.A0.o(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                uy8 uy8Var = (uy8) this.c;
                uy8Var.f = true;
                uy8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
