package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class en1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public en1(Object obj, float f, byte b) {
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
                ov1 ov1Var = (ov1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Z8 = floatValue;
                ov1Var.d9 = floatValue / f;
                View view = ov1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i2 = ChatActivityEnterView.X7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy1 iy1Var = chatActivityEnterView.F0;
                if (iy1Var != null) {
                    iy1Var.setAlpha(1.0f - floatValue2);
                }
                fx1 fx1Var = chatActivityEnterView.N4;
                float S1 = gl.S1(1.0f, 0.6f, floatValue2);
                fx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = fx1Var.b;
                chatActivityEnterView2.h = S1;
                chatActivityEnterView2.x2();
                fx1 fx1Var2 = chatActivityEnterView.P4;
                fx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = fx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.x2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((t7) obj).c;
                fx1 fx1Var3 = chatActivityEnterView4.N4;
                float S12 = gl.S1(0.6f, 1.0f, floatValue3);
                fx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = fx1Var3.b;
                chatActivityEnterView5.h = S12;
                chatActivityEnterView5.x2();
                fx1 fx1Var4 = chatActivityEnterView4.P4;
                fx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = fx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.x2();
                return;
            case 3:
                ((b82) obj).Q.setTranslationY(gl.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                xn4 xn4Var = (xn4) obj;
                WindowManager.LayoutParams layoutParams = xn4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                xn4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                xn4Var.v();
                return;
            case 6:
                ((lm8) obj).S.setTranslationY(gl.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                z19 z19Var = (z19) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float S13 = gl.S1(0.0f, f, floatValue6);
                z19Var.a.setTranslationX(S13);
                z19Var.b.setTranslationX(S13);
                ImageView imageView = z19Var.c;
                imageView.setTranslationX(S13);
                qh2 qh2Var = z19Var.f;
                if (ve6.a0) {
                    i = gl.M(32.0f);
                } else {
                    i = -gl.M(32.0f);
                }
                qh2Var.setTranslationX(i + S13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                qh2Var.setScaleX(f2);
                qh2Var.setScaleY(f2);
                qh2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                return;
            case 8:
                guc gucVar = (guc) obj;
                gucVar.getClass();
                gucVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                gucVar.a.invalidate();
                return;
            default:
                tyc tycVar = (tyc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tycVar.c = tycVar.c();
                tycVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                tycVar.s = z;
                return;
        }
    }
}
