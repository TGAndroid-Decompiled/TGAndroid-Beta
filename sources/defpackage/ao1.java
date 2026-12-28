package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class ao1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public ao1(Object obj, float f, byte b) {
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
                uy1 uy1Var = chatActivityEnterView.I0;
                if (uy1Var != null) {
                    uy1Var.setAlpha(1.0f - floatValue2);
                }
                rx1 rx1Var = chatActivityEnterView.Q4;
                float V1 = nm.V1(1.0f, 0.6f, floatValue2);
                rx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = rx1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.E2();
                rx1 rx1Var2 = chatActivityEnterView.S4;
                rx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = rx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.E2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((t7) obj).c;
                rx1 rx1Var3 = chatActivityEnterView4.Q4;
                float V12 = nm.V1(0.6f, 1.0f, floatValue3);
                rx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = rx1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.E2();
                rx1 rx1Var4 = chatActivityEnterView4.S4;
                rx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = rx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.E2();
                return;
            case 3:
                ((o82) obj).T.setTranslationY(nm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                oq4 oq4Var = (oq4) obj;
                WindowManager.LayoutParams layoutParams = oq4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oq4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                oq4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                oq4Var.v();
                return;
            case 6:
                s sVar = (s) obj;
                float exp = (float) Math.exp(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sVar.d2 = exp;
                float f3 = (exp - 1.0f) / (f - 1.0f);
                sVar.D0 = f3;
                sVar.V.G(f3);
                return;
            case 7:
                ((iq8) obj).V.setTranslationY(nm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                w59 w59Var = (w59) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = nm.V1(0.0f, f, floatValue6);
                w59Var.a.setTranslationX(V13);
                w59Var.b.setTranslationX(V13);
                ImageView imageView = w59Var.c;
                imageView.setTranslationX(V13);
                ji2 ji2Var = w59Var.f;
                if (ki6.a0) {
                    i = nm.M(32.0f);
                } else {
                    i = -nm.M(32.0f);
                }
                ji2Var.setTranslationX(i + V13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                ji2Var.setScaleX(f4);
                ji2Var.setScaleY(f4);
                ji2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                return;
            case 9:
                gmf gmfVar = (gmf) obj;
                gmfVar.getClass();
                gmfVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                gmfVar.a.invalidate();
                return;
            default:
                uqf uqfVar = (uqf) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uqfVar.c = uqfVar.c();
                uqfVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                uqfVar.s = z;
                return;
        }
    }
}
