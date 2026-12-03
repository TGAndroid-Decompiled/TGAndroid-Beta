package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hm implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public hm(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                om omVar = (om) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                omVar.lastDrawnCy = ol.S1(f4, f3, floatValue);
                omVar.lastDrawnCx = ol.S1(f2, f, floatValue);
                return;
            case 1:
                vl1 vl1Var = (vl1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl1Var.k = ig4.A(f3, f4, floatValue2, f4);
                vl1Var.l = ig4.A(f, f2, floatValue2, f2);
                vl1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.Y7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = ig4.A(f3, f4, floatValue3, f4);
                oda odaVar = chatActivityEnterView.q0;
                if (odaVar != null) {
                    odaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.B2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pv4 pv4Var = ((wn3) ((vn3) obj).b).a;
                pv4Var.d = ig4.A(f3, f4, floatValue4, f4);
                pv4Var.i = ig4.A(f, f2, floatValue4, f2);
                return;
            default:
                wc1 wc1Var = (wc1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yt9 yt9Var = wc1Var.a;
                yt9Var.setScaleX(ol.S1(f4, f3, floatValue5));
                yt9Var.setScaleY(ol.S1(f4, f3, floatValue5));
                yt9Var.setTranslationX(f2 * floatValue5);
                yt9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                yt9Var.setAlpha(f5);
                wc1Var.s = f5;
                wc1Var.invalidate();
                return;
        }
    }
}
