package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class an implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public an(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                hn hnVar = (hn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnVar.lastDrawnCy = hm.R1(f4, f3, floatValue);
                hnVar.lastDrawnCx = hm.R1(f2, f, floatValue);
                return;
            case 1:
                ul1 ul1Var = (ul1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul1Var.k = te4.A(f3, f4, floatValue2, f4);
                ul1Var.l = te4.A(f, f2, floatValue2, f2);
                ul1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.f8;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = te4.A(f3, f4, floatValue3, f4);
                vaa vaaVar = chatActivityEnterView.q0;
                if (vaaVar != null) {
                    vaaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.F2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                au4 au4Var = ((gn3) ((fn3) obj).b).a;
                au4Var.d = te4.A(f3, f4, floatValue4, f4);
                au4Var.i = te4.A(f, f2, floatValue4, f2);
                return;
            default:
                zc1 zc1Var = (zc1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hr9 hr9Var = zc1Var.a;
                hr9Var.setScaleX(hm.R1(f4, f3, floatValue5));
                hr9Var.setScaleY(hm.R1(f4, f3, floatValue5));
                hr9Var.setTranslationX(f2 * floatValue5);
                hr9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                hr9Var.setAlpha(f5);
                zc1Var.s = f5;
                zc1Var.invalidate();
                return;
        }
    }
}
