package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nm implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public nm(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                um umVar = (um) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                umVar.lastDrawnCy = ul.T1(f4, f3, floatValue);
                umVar.lastDrawnCx = ul.T1(f2, f, floatValue);
                return;
            case 1:
                bm1 bm1Var = (bm1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bm1Var.k = xg4.A(f3, f4, floatValue2, f4);
                bm1Var.l = xg4.A(f, f2, floatValue2, f2);
                bm1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = xg4.A(f3, f4, floatValue3, f4);
                hfa hfaVar = chatActivityEnterView.q0;
                if (hfaVar != null) {
                    hfaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.z2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ew4 ew4Var = ((co3) ((bo3) obj).b).a;
                ew4Var.d = xg4.A(f3, f4, floatValue4, f4);
                ew4Var.i = xg4.A(f, f2, floatValue4, f2);
                return;
            default:
                cd1 cd1Var = (cd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pv9 pv9Var = cd1Var.a;
                pv9Var.setScaleX(ul.T1(f4, f3, floatValue5));
                pv9Var.setScaleY(ul.T1(f4, f3, floatValue5));
                pv9Var.setTranslationX(f2 * floatValue5);
                pv9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                pv9Var.setAlpha(f5);
                cd1Var.s = f5;
                cd1Var.invalidate();
                return;
        }
    }
}
