package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class rp1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public rp1(Object obj, float f, byte b) {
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
                yx1 yx1Var = (yx1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.f9 = floatValue;
                yx1Var.j9 = floatValue / f;
                View view = yx1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w02 w02Var = chatActivityEnterView.I0;
                if (w02Var != null) {
                    w02Var.setAlpha(1.0f - floatValue2);
                }
                sz1 sz1Var = chatActivityEnterView.Q4;
                float V1 = cn.V1(1.0f, 0.6f, floatValue2);
                sz1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = sz1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.E2();
                sz1 sz1Var2 = chatActivityEnterView.S4;
                sz1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = sz1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.E2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                sz1 sz1Var3 = chatActivityEnterView4.Q4;
                float V12 = cn.V1(0.6f, 1.0f, floatValue3);
                sz1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = sz1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.E2();
                sz1 sz1Var4 = chatActivityEnterView4.S4;
                sz1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = sz1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.E2();
                return;
            case 3:
                ((va2) obj).T.setTranslationY(cn.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                su4 su4Var = (su4) obj;
                WindowManager.LayoutParams layoutParams = su4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                su4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                su4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                su4Var.v();
                return;
            case 6:
                s sVar = (s) obj;
                float exp = (float) Math.exp(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sVar.a2 = exp;
                float f3 = (exp - 1.0f) / (f - 1.0f);
                sVar.D0 = f3;
                sVar.V.E(f3);
                return;
            case 7:
                ((xy8) obj).V.setTranslationY(cn.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                ze9 ze9Var = (ze9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = cn.V1(0.0f, f, floatValue6);
                ze9Var.a.setTranslationX(V13);
                ze9Var.b.setTranslationX(V13);
                ImageView imageView = ze9Var.c;
                imageView.setTranslationX(V13);
                fl2 fl2Var = ze9Var.f;
                if (xo6.a0) {
                    i = cn.M(32.0f);
                } else {
                    i = -cn.M(32.0f);
                }
                fl2Var.setTranslationX(i + V13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                fl2Var.setScaleX(f4);
                fl2Var.setScaleY(f4);
                fl2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                return;
            case 9:
                mcd mcdVar = (mcd) obj;
                mcdVar.getClass();
                mcdVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                mcdVar.a.invalidate();
                return;
            default:
                ygd ygdVar = (ygd) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ygdVar.c = ygdVar.c();
                ygdVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                ygdVar.s = z;
                return;
        }
    }
}
