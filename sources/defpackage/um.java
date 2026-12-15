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
                gm1Var.k = io4.z(f3, f4, floatValue2, f4);
                gm1Var.l = io4.z(f, f2, floatValue2, f2);
                gm1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.U7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float z = io4.z(f3, f4, floatValue3, f4);
                cha chaVar = chatActivityEnterView.q0;
                if (chaVar != null) {
                    chaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(z);
                }
                chatActivityEnterView.R0.setTranslationX(z);
                chatActivityEnterView.H = z;
                chatActivityEnterView.z2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ww4 ww4Var = ((ro3) ((qo3) obj).b).a;
                ww4Var.d = io4.z(f3, f4, floatValue4, f4);
                ww4Var.i = io4.z(f, f2, floatValue4, f2);
                return;
            default:
                kd1 kd1Var = (kd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx9 lx9Var = kd1Var.a;
                lx9Var.setScaleX(bm.U1(f4, f3, floatValue5));
                lx9Var.setScaleY(bm.U1(f4, f3, floatValue5));
                lx9Var.setTranslationX(f2 * floatValue5);
                lx9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                lx9Var.setAlpha(f5);
                kd1Var.s = f5;
                kd1Var.invalidate();
                return;
        }
    }
}
