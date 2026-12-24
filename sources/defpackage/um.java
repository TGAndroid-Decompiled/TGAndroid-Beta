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
                bnVar.lastDrawnCy = bm.V1(f4, f3, floatValue);
                bnVar.lastDrawnCx = bm.V1(f2, f, floatValue);
                return;
            case 1:
                dm1 dm1Var = (dm1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dm1Var.k = ho4.z(f3, f4, floatValue2, f4);
                dm1Var.l = ho4.z(f, f2, floatValue2, f2);
                dm1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.V7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float z = ho4.z(f3, f4, floatValue3, f4);
                bja bjaVar = chatActivityEnterView.q0;
                if (bjaVar != null) {
                    bjaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(z);
                }
                chatActivityEnterView.R0.setTranslationX(z);
                chatActivityEnterView.H = z;
                chatActivityEnterView.A2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ex4 ex4Var = ((so3) ((ro3) obj).b).a;
                ex4Var.d = ho4.z(f3, f4, floatValue4, f4);
                ex4Var.i = ho4.z(f, f2, floatValue4, f2);
                return;
            default:
                hd1 hd1Var = (hd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jz9 jz9Var = hd1Var.a;
                jz9Var.setScaleX(bm.V1(f4, f3, floatValue5));
                jz9Var.setScaleY(bm.V1(f4, f3, floatValue5));
                jz9Var.setTranslationX(f2 * floatValue5);
                jz9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                jz9Var.setAlpha(f5);
                hd1Var.s = f5;
                hd1Var.invalidate();
                return;
        }
    }
}
