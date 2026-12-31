package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class in implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public in(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChatActivityEnterView chatActivityEnterView;
        float max;
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                pn pnVar = (pn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pnVar.lastDrawnCy = pm.V1(f4, f3, floatValue);
                pnVar.lastDrawnCx = pm.V1(f2, f, floatValue);
                return;
            case 1:
                rl1 rl1Var = (rl1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl1Var.k = of4.A(f3, f4, floatValue2, f4);
                rl1Var.l = of4.A(f, f2, floatValue2, f2);
                rl1Var.a.a(f3, f, false);
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lv4 lv4Var = ((on3) ((nn3) obj).b).a;
                lv4Var.d = of4.A(f3, f4, floatValue3, f4);
                lv4Var.i = of4.A(f, f2, floatValue3, f2);
                return;
            case 3:
                s sVar = (s) obj;
                nve nveVar = sVar.L;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.P2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.H.setFlashK(view.getAlpha());
                ChatActivityEnterView.s9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.t9;
                if (weakReference != null) {
                    chatActivityEnterView = (ChatActivityEnterView) weakReference.get();
                } else {
                    chatActivityEnterView = null;
                }
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.W2();
                }
                for (int i = 0; i < nveVar.getChildCount(); i++) {
                    View childAt = nveVar.getChildAt(i);
                    if (childAt.getBackground() instanceof cn0) {
                        ((cn0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                cn0 cn0Var = sVar.Q2;
                if (cn0Var != null) {
                    cn0Var.updateColors();
                }
                sVar.S1.invalidate();
                Activity parentActivity = sVar.f.getParentActivity();
                if (parentActivity != null) {
                    WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                    int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
                    if (i2 < 0 && floatValue4 >= 1.0f) {
                        max = -1.0f;
                    } else {
                        if (i2 < 0) {
                            f2 = f;
                        }
                        max = Math.max(0.01f, ((f2 - f) * floatValue4) + f);
                    }
                    attributes.screenBrightness = max;
                    parentActivity.getWindow().setAttributes(attributes);
                    return;
                }
                return;
            default:
                yc1 yc1Var = (yc1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps9 ps9Var = yc1Var.a;
                ps9Var.setScaleX(pm.V1(f4, f3, floatValue5));
                ps9Var.setScaleY(pm.V1(f4, f3, floatValue5));
                ps9Var.setTranslationX(f2 * floatValue5);
                ps9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                ps9Var.setAlpha(f5);
                yc1Var.s = f5;
                yc1Var.invalidate();
                return;
        }
    }
}
