package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class co1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public co1(Object obj, float f, byte b) {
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
                kw1 kw1Var = (kw1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Z8 = floatValue;
                kw1Var.d9 = floatValue / f;
                View view = kw1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i2 = ChatActivityEnterView.W7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez1 ez1Var = chatActivityEnterView.F0;
                if (ez1Var != null) {
                    ez1Var.setAlpha(1.0f - floatValue2);
                }
                cy1 cy1Var = chatActivityEnterView.N4;
                float U1 = bm.U1(1.0f, 0.6f, floatValue2);
                cy1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cy1Var.b;
                chatActivityEnterView2.h = U1;
                chatActivityEnterView2.v2();
                cy1 cy1Var2 = chatActivityEnterView.P4;
                cy1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = cy1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.v2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                cy1 cy1Var3 = chatActivityEnterView4.N4;
                float U12 = bm.U1(0.6f, 1.0f, floatValue3);
                cy1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = cy1Var3.b;
                chatActivityEnterView5.h = U12;
                chatActivityEnterView5.v2();
                cy1 cy1Var4 = chatActivityEnterView4.P4;
                cy1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = cy1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.v2();
                return;
            case 3:
                ((x82) obj).Q.setTranslationY(bm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                gp4 gp4Var = (gp4) obj;
                WindowManager.LayoutParams layoutParams = gp4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gp4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                gp4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                gp4Var.v();
                return;
            case 6:
                ((xp8) obj).S.setTranslationY(bm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                s59 s59Var = (s59) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float U13 = bm.U1(0.0f, f, floatValue6);
                s59Var.a.setTranslationX(U13);
                s59Var.b.setTranslationX(U13);
                ImageView imageView = s59Var.c;
                imageView.setTranslationX(U13);
                mi2 mi2Var = s59Var.f;
                if (kh6.a0) {
                    i = bm.M(32.0f);
                } else {
                    i = -bm.M(32.0f);
                }
                mi2Var.setTranslationX(i + U13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                mi2Var.setScaleX(f2);
                mi2Var.setScaleY(f2);
                mi2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                return;
            case 8:
                txc txcVar = (txc) obj;
                txcVar.getClass();
                txcVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                txcVar.a.invalidate();
                return;
            default:
                f2d f2dVar = (f2d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f2dVar.c = f2dVar.c();
                f2dVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                f2dVar.s = z;
                return;
        }
    }
}
