package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class um implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public um(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                bn bnVar = (bn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bnVar.lastDrawnCy = bm.U1(f4, f3, floatValue);
                bnVar.lastDrawnCx = bm.U1(f2, f, floatValue);
                return;
            case 1:
                gm1 gm1Var = (gm1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm1Var.k = bh4.A(f3, f4, floatValue2, f4);
                gm1Var.l = bh4.A(f, f2, floatValue2, f2);
                gm1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = bh4.A(f3, f4, floatValue3, f4);
                cga cgaVar = chatActivityEnterView.q0;
                if (cgaVar != null) {
                    cgaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.z2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4 jw4Var = ((fo3) ((eo3) obj).b).a;
                jw4Var.d = bh4.A(f3, f4, floatValue4, f4);
                jw4Var.i = bh4.A(f, f2, floatValue4, f2);
                return;
            default:
                hd1 hd1Var = (hd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lw9 lw9Var = hd1Var.a;
                lw9Var.setScaleX(bm.U1(f4, f3, floatValue5));
                lw9Var.setScaleY(bm.U1(f4, f3, floatValue5));
                lw9Var.setTranslationX(f2 * floatValue5);
                lw9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                lw9Var.setAlpha(f5);
                hd1Var.s = f5;
                hd1Var.invalidate();
                return;
        }
    }
}
