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
                    xp3 xp3Var = chatActivityEnterView.j1;
                    if (xp3Var != null) {
                        xp3Var.o();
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
                xr8 xr8Var = (xr8) obj;
                xr8Var.I.e();
                xr8Var.b = f;
                if (f <= 0.0f) {
                    xr8Var.H = -1;
                }
                xr8Var.c(true);
                xr8Var.f = false;
                if (xr8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    xr8Var.Q.run();
                    return;
                }
                return;
            case 5:
                u49 u49Var = (u49) obj;
                l1d l1dVar = u49Var.r;
                l1dVar.getClass();
                l1dVar.setLayerType(0, null);
                if (f == 0.0f) {
                    u49Var.b();
                    return;
                } else if (!u49Var.S) {
                    ValueAnimator valueAnimator = u49Var.Q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(u49Var.R, 1.0f);
                    u49Var.Q = ofFloat2;
                    ofFloat2.setDuration(320L);
                    u49Var.Q.setInterpolator(f73.g);
                    u49Var.Q.addUpdateListener(new p49(u49Var, (byte) 0));
                    u49Var.Q.start();
                    return;
                } else {
                    return;
                }
            case 6:
                cc9 cc9Var = (cc9) obj;
                cc9Var.G = f;
                cc9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                owa owaVar = (owa) obj;
                owaVar.w = f;
                colorMatrix.setSaturation(f);
                if (vxb.I.o()) {
                    bm.h(colorMatrix, (1.0f - owaVar.w) * (-0.3f));
                }
                owaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                z0d z0dVar = (z0d) obj;
                if (z0dVar.s0 == animator) {
                    z0dVar.s0 = null;
                    z0dVar.T0(f);
                    z0dVar.x0.m(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                xr8 xr8Var = (xr8) this.c;
                xr8Var.f = true;
                xr8Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
