package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class bo1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public bo1(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        boolean z = false;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.g9 = floatValue;
                yv1Var.k9 = floatValue / f;
                View view = yv1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vy1 vy1Var = chatActivityEnterView.I0;
                if (vy1Var != null) {
                    vy1Var.setAlpha(1.0f - floatValue2);
                }
                sx1 sx1Var = chatActivityEnterView.Q4;
                float V1 = nm.V1(1.0f, 0.6f, floatValue2);
                sx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = sx1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.E2();
                sx1 sx1Var2 = chatActivityEnterView.S4;
                sx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = sx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.E2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((t7) obj).c;
                sx1 sx1Var3 = chatActivityEnterView4.Q4;
                float V12 = nm.V1(0.6f, 1.0f, floatValue3);
                sx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = sx1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.E2();
                sx1 sx1Var4 = chatActivityEnterView4.S4;
                sx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = sx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.E2();
                return;
            case 3:
                ((p82) obj).T.setTranslationY(nm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 4:
                ArrayList arrayList = (ArrayList) obj;
                float floatValue4 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    View view2 = (View) arrayList.get(i2);
                    if (view2 != null) {
                        view2.setTranslationY(f * floatValue4);
                    }
                }
                return;
            case 5:
                pq4 pq4Var = (pq4) obj;
                WindowManager.LayoutParams layoutParams = pq4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                pq4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                pq4Var.v();
                return;
            case 6:
                s sVar = (s) obj;
                float exp = (float) Math.exp(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sVar.e2 = exp;
                float f3 = (exp - 1.0f) / (f - 1.0f);
                sVar.E0 = f3;
                sVar.W.G(f3);
                return;
            case 7:
                ((as8) obj).V.setTranslationY(nm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                p79 p79Var = (p79) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = nm.V1(0.0f, f, floatValue6);
                p79Var.a.setTranslationX(V13);
                p79Var.b.setTranslationX(V13);
                ImageView imageView = p79Var.c;
                imageView.setTranslationX(V13);
                ki2 ki2Var = p79Var.f;
                if (fj6.a0) {
                    i = nm.M(32.0f);
                } else {
                    i = -nm.M(32.0f);
                }
                ki2Var.setTranslationX(i + V13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                ki2Var.setScaleX(f4);
                ki2Var.setScaleY(f4);
                ki2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                return;
            case 9:
                aqf aqfVar = (aqf) obj;
                aqfVar.getClass();
                aqfVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                aqfVar.a.invalidate();
                return;
            default:
                nuf nufVar = (nuf) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nufVar.c = nufVar.c();
                nufVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                nufVar.s = z;
                return;
        }
    }
}
