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
                vj0 vj0Var = (vj0) obj;
                vj0Var.g = f;
                vj0Var.invalidateSelf();
                return;
            case 2:
                w01 w01Var = (w01) obj;
                w01Var.i = f;
                w01Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    p02 p02Var = chatActivityEnterView.I0;
                    if (p02Var != null) {
                        p02Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    nt3 nt3Var = chatActivityEnterView.m1;
                    if (nt3Var != null) {
                        nt3Var.o();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lp1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(d93.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                d09 d09Var = (d09) obj;
                d09Var.L.e();
                d09Var.b = f;
                if (f <= 0.0f) {
                    d09Var.K = -1;
                }
                d09Var.c(true);
                d09Var.f = false;
                if (d09Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    d09Var.T.run();
                    return;
                }
                return;
            case 5:
                gd9 gd9Var = (gd9) obj;
                cye cyeVar = gd9Var.r;
                cyeVar.getClass();
                cyeVar.setLayerType(0, null);
                if (f == 0.0f) {
                    gd9Var.b();
                    return;
                } else if (!gd9Var.V) {
                    ValueAnimator valueAnimator = gd9Var.T;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(gd9Var.U, 1.0f);
                    gd9Var.T = ofFloat2;
                    ofFloat2.setDuration(320L);
                    gd9Var.T.setInterpolator(d93.g);
                    gd9Var.T.addUpdateListener(new bd9(gd9Var, (byte) 0));
                    gd9Var.T.start();
                    return;
                } else {
                    return;
                }
            case 6:
                tk9 tk9Var = (tk9) obj;
                tk9Var.J = f;
                tk9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                g6b g6bVar = (g6b) obj;
                g6bVar.w = f;
                colorMatrix.setSaturation(f);
                if (ord.I.o()) {
                    an.h(colorMatrix, (1.0f - g6bVar.w) * (-0.3f));
                }
                g6bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                pxe pxeVar = (pxe) obj;
                if (pxeVar.v0 == animator) {
                    pxeVar.v0 = null;
                    pxeVar.c1(f);
                    pxeVar.A0.m(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                d09 d09Var = (d09) this.c;
                d09Var.f = true;
                d09Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
