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
                yj0 yj0Var = (yj0) obj;
                yj0Var.g = f;
                yj0Var.invalidateSelf();
                return;
            case 2:
                c11 c11Var = (c11) obj;
                c11Var.i = f;
                c11Var.b.invalidate();
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    w02 w02Var = chatActivityEnterView.I0;
                    if (w02Var != null) {
                        w02Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    ut3 ut3Var = chatActivityEnterView.m1;
                    if (ut3Var != null) {
                        ut3Var.n();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new rp1(this, f, (byte) 2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(m93.g);
                    ofFloat.start();
                    return;
                }
                return;
            case 4:
                h09 h09Var = (h09) obj;
                h09Var.L.e();
                h09Var.b = f;
                if (f <= 0.0f) {
                    h09Var.K = -1;
                }
                h09Var.c(true);
                h09Var.f = false;
                if (h09Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    h09Var.T.run();
                    return;
                }
                return;
            case 5:
                kd9 kd9Var = (kd9) obj;
                ved vedVar = kd9Var.r;
                vedVar.getClass();
                vedVar.setLayerType(0, null);
                if (f == 0.0f) {
                    kd9Var.b();
                    return;
                } else if (!kd9Var.V) {
                    ValueAnimator valueAnimator = kd9Var.T;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(kd9Var.U, 1.0f);
                    kd9Var.T = ofFloat2;
                    ofFloat2.setDuration(320L);
                    kd9Var.T.setInterpolator(m93.g);
                    kd9Var.T.addUpdateListener(new fd9(kd9Var, (byte) 0));
                    kd9Var.T.start();
                    return;
                } else {
                    return;
                }
            case 6:
                zk9 zk9Var = (zk9) obj;
                zk9Var.J = f;
                zk9Var.invalidate();
                return;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                n6b n6bVar = (n6b) obj;
                n6bVar.w = f;
                colorMatrix.setSaturation(f);
                if (l8c.I.o()) {
                    cn.h(colorMatrix, (1.0f - n6bVar.w) * (-0.3f));
                }
                n6bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            default:
                ied iedVar = (ied) obj;
                if (iedVar.v0 == animator) {
                    iedVar.v0 = null;
                    iedVar.a1(f);
                    iedVar.A0.n(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                h09 h09Var = (h09) this.c;
                h09Var.f = true;
                h09Var.c = this.b;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
