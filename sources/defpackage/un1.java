package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class un1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public un1(Object obj, float f, byte b) {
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
                zv1 zv1Var = (zv1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.b9 = floatValue;
                zv1Var.f9 = floatValue / f;
                View view = zv1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i2 = ChatActivityEnterView.V7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty1 ty1Var = chatActivityEnterView.F0;
                if (ty1Var != null) {
                    ty1Var.setAlpha(1.0f - floatValue2);
                }
                rx1 rx1Var = chatActivityEnterView.N4;
                float V1 = bm.V1(1.0f, 0.6f, floatValue2);
                rx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = rx1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.w2();
                rx1 rx1Var2 = chatActivityEnterView.P4;
                rx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = rx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.w2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                rx1 rx1Var3 = chatActivityEnterView4.N4;
                float V12 = bm.V1(0.6f, 1.0f, floatValue3);
                rx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = rx1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.w2();
                rx1 rx1Var4 = chatActivityEnterView4.P4;
                rx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = rx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.w2();
                return;
            case 3:
                ((q82) obj).Q.setTranslationY(bm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 4:
                ArrayList arrayList = (ArrayList) obj;
                float floatValue4 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    View view2 = (View) arrayList.get(i3);
                    if (view2 != null) {
                        view2.setTranslationY(f * floatValue4);
                    }
                }
                return;
            case 5:
                tp4 tp4Var = (tp4) obj;
                WindowManager.LayoutParams layoutParams = tp4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                tp4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                tp4Var.v();
                return;
            case 6:
                ((js8) obj).S.setTranslationY(bm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                j89 j89Var = (j89) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = bm.V1(0.0f, f, floatValue6);
                j89Var.a.setTranslationX(V13);
                j89Var.b.setTranslationX(V13);
                ImageView imageView = j89Var.c;
                imageView.setTranslationX(V13);
                yi2 yi2Var = j89Var.f;
                if (wi6.a0) {
                    i = bm.M(32.0f);
                } else {
                    i = -bm.M(32.0f);
                }
                yi2Var.setTranslationX(i + V13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                yi2Var.setScaleX(f2);
                yi2Var.setScaleY(f2);
                yi2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                return;
            case 8:
                x2d x2dVar = (x2d) obj;
                x2dVar.getClass();
                x2dVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                x2dVar.a.invalidate();
                return;
            default:
                j7d j7dVar = (j7d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j7dVar.c = j7dVar.c();
                j7dVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                j7dVar.s = z;
                return;
        }
    }
}
