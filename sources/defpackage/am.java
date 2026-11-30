package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class am implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public am(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                hm hmVar = (hm) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hmVar.lastDrawnCy = hl.S1(f4, f3, floatValue);
                hmVar.lastDrawnCx = hl.S1(f2, f, floatValue);
                return;
            case 1:
                wk1 wk1Var = (wk1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wk1Var.k = se4.A(f3, f4, floatValue2, f4);
                wk1Var.l = se4.A(f, f2, floatValue2, f2);
                wk1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.X7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = se4.A(f3, f4, floatValue3, f4);
                vba vbaVar = chatActivityEnterView.q0;
                if (vbaVar != null) {
                    vbaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.B2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                au4 au4Var = ((lm3) ((km3) obj).b).a;
                au4Var.d = se4.A(f3, f4, floatValue4, f4);
                au4Var.i = se4.A(f, f2, floatValue4, f2);
                return;
            default:
                zb1 zb1Var = (zb1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs9 fs9Var = zb1Var.a;
                fs9Var.setScaleX(hl.S1(f4, f3, floatValue5));
                fs9Var.setScaleY(hl.S1(f4, f3, floatValue5));
                fs9Var.setTranslationX(f2 * floatValue5);
                fs9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                fs9Var.setAlpha(f5);
                zb1Var.s = f5;
                zb1Var.invalidate();
                return;
        }
    }
}
