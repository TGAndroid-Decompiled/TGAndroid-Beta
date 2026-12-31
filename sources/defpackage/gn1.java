package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class gn1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public gn1(Object obj, float f, byte b) {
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
                wu1 wu1Var = (wu1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.g9 = floatValue;
                wu1Var.k9 = floatValue / f;
                View view = wu1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ux1 ux1Var = chatActivityEnterView.I0;
                if (ux1Var != null) {
                    ux1Var.setAlpha(1.0f - floatValue2);
                }
                qw1 qw1Var = chatActivityEnterView.Q4;
                float V1 = pm.V1(1.0f, 0.6f, floatValue2);
                qw1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = qw1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.F2();
                qw1 qw1Var2 = chatActivityEnterView.S4;
                qw1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = qw1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.F2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                qw1 qw1Var3 = chatActivityEnterView4.Q4;
                float V12 = pm.V1(0.6f, 1.0f, floatValue3);
                qw1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = qw1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.F2();
                qw1 qw1Var4 = chatActivityEnterView4.S4;
                qw1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = qw1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.F2();
                return;
            case 3:
                ((i72) obj).T.setTranslationY(pm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                do4 do4Var = (do4) obj;
                WindowManager.LayoutParams layoutParams = do4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                do4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                do4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                do4Var.v();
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
                ((fn8) obj).V.setTranslationY(pm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                g29 g29Var = (g29) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = pm.V1(0.0f, f, floatValue6);
                g29Var.a.setTranslationX(V13);
                g29Var.b.setTranslationX(V13);
                ImageView imageView = g29Var.c;
                imageView.setTranslationX(V13);
                xg2 xg2Var = g29Var.f;
                if (rf6.a0) {
                    i = pm.M(32.0f);
                } else {
                    i = -pm.M(32.0f);
                }
                xg2Var.setTranslationX(i + V13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                xg2Var.setScaleX(f4);
                xg2Var.setScaleY(f4);
                xg2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                return;
            case 9:
                dyf dyfVar = (dyf) obj;
                dyfVar.getClass();
                dyfVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                dyfVar.a.invalidate();
                return;
            default:
                l2g l2gVar = (l2g) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l2gVar.c = l2gVar.c();
                l2gVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                l2gVar.s = z;
                return;
        }
    }
}
