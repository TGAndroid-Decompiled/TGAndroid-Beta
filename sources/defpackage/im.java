package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class im implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public im(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                pm pmVar = (pm) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pmVar.lastDrawnCy = pl.T1(f4, f3, floatValue);
                pmVar.lastDrawnCx = pl.T1(f2, f, floatValue);
                return;
            case 1:
                vl1 vl1Var = (vl1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl1Var.k = tg4.A(f3, f4, floatValue2, f4);
                vl1Var.l = tg4.A(f, f2, floatValue2, f2);
                vl1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.Y7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = tg4.A(f3, f4, floatValue3, f4);
                wea weaVar = chatActivityEnterView.q0;
                if (weaVar != null) {
                    weaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.z2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv4 zv4Var = ((wn3) ((vn3) obj).b).a;
                zv4Var.d = tg4.A(f3, f4, floatValue4, f4);
                zv4Var.i = tg4.A(f, f2, floatValue4, f2);
                return;
            default:
                xc1 xc1Var = (xc1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev9 ev9Var = xc1Var.a;
                ev9Var.setScaleX(pl.T1(f4, f3, floatValue5));
                ev9Var.setScaleY(pl.T1(f4, f3, floatValue5));
                ev9Var.setTranslationX(f2 * floatValue5);
                ev9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                ev9Var.setAlpha(f5);
                xc1Var.s = f5;
                xc1Var.invalidate();
                return;
        }
    }
}
