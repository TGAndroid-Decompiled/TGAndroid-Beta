package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class pp1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public pp1(Object obj, float f, byte b) {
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
                wx1 wx1Var = (wx1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.f9 = floatValue;
                wx1Var.j9 = floatValue / f;
                View view = wx1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u02 u02Var = chatActivityEnterView.I0;
                if (u02Var != null) {
                    u02Var.setAlpha(1.0f - floatValue2);
                }
                qz1 qz1Var = chatActivityEnterView.Q4;
                float V1 = cn.V1(1.0f, 0.6f, floatValue2);
                qz1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = qz1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.E2();
                qz1 qz1Var2 = chatActivityEnterView.S4;
                qz1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = qz1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.E2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                qz1 qz1Var3 = chatActivityEnterView4.Q4;
                float V12 = cn.V1(0.6f, 1.0f, floatValue3);
                qz1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = qz1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.E2();
                qz1 qz1Var4 = chatActivityEnterView4.S4;
                qz1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = qz1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.E2();
                return;
            case 3:
                ((ta2) obj).T.setTranslationY(cn.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                qu4 qu4Var = (qu4) obj;
                WindowManager.LayoutParams layoutParams = qu4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qu4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                qu4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                qu4Var.v();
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
                ((xx8) obj).V.setTranslationY(cn.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                ae9 ae9Var = (ae9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = cn.V1(0.0f, f, floatValue6);
                ae9Var.a.setTranslationX(V13);
                ae9Var.b.setTranslationX(V13);
                ImageView imageView = ae9Var.c;
                imageView.setTranslationX(V13);
                dl2 dl2Var = ae9Var.f;
                if (uo6.a0) {
                    i = cn.M(32.0f);
                } else {
                    i = -cn.M(32.0f);
                }
                dl2Var.setTranslationX(i + V13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                dl2Var.setScaleX(f4);
                dl2Var.setScaleY(f4);
                dl2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                return;
            case 9:
                cbd cbdVar = (cbd) obj;
                cbdVar.getClass();
                cbdVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                cbdVar.a.invalidate();
                return;
            default:
                rfd rfdVar = (rfd) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rfdVar.c = rfdVar.c();
                rfdVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                rfdVar.s = z;
                return;
        }
    }
}
