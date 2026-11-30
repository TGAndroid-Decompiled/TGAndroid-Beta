package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public sm1(Object obj, float f, byte b) {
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
                cv1 cv1Var = (cv1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Y8 = floatValue;
                cv1Var.c9 = floatValue / f;
                View view = cv1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i2 = ChatActivityEnterView.X7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1 wx1Var = chatActivityEnterView.F0;
                if (wx1Var != null) {
                    wx1Var.setAlpha(1.0f - floatValue2);
                }
                tw1 tw1Var = chatActivityEnterView.N4;
                float S1 = gl.S1(1.0f, 0.6f, floatValue2);
                tw1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = tw1Var.b;
                chatActivityEnterView2.h = S1;
                chatActivityEnterView2.x2();
                tw1 tw1Var2 = chatActivityEnterView.P4;
                tw1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = tw1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.x2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((t7) obj).c;
                tw1 tw1Var3 = chatActivityEnterView4.N4;
                float S12 = gl.S1(0.6f, 1.0f, floatValue3);
                tw1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = tw1Var3.b;
                chatActivityEnterView5.h = S12;
                chatActivityEnterView5.x2();
                tw1 tw1Var4 = chatActivityEnterView4.P4;
                tw1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = tw1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.x2();
                return;
            case 3:
                ((g72) obj).F.setTranslationY(gl.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                um4 um4Var = (um4) obj;
                WindowManager.LayoutParams layoutParams = um4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                um4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                um4Var.v();
                return;
            case 6:
                ((yj8) obj).S.setTranslationY(gl.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                nz8 nz8Var = (nz8) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float S13 = gl.S1(0.0f, f, floatValue6);
                nz8Var.a.setTranslationX(S13);
                nz8Var.b.setTranslationX(S13);
                ImageView imageView = nz8Var.c;
                imageView.setTranslationX(S13);
                xg2 xg2Var = nz8Var.f;
                if (sc6.a0) {
                    i = gl.M(32.0f);
                } else {
                    i = -gl.M(32.0f);
                }
                xg2Var.setTranslationX(i + S13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                xg2Var.setScaleX(f2);
                xg2Var.setScaleY(f2);
                xg2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                return;
            case 8:
                trc trcVar = (trc) obj;
                trcVar.getClass();
                trcVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                trcVar.a.invalidate();
                return;
            default:
                ewc ewcVar = (ewc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewcVar.c = ewcVar.c();
                ewcVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                ewcVar.s = z;
                return;
        }
    }
}
