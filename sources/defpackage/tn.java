package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class tn implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public tn(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                ao aoVar = (ao) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aoVar.lastDrawnCy = an.V1(f4, f3, floatValue);
                aoVar.lastDrawnCx = an.V1(f2, f, floatValue);
                return;
            case 1:
                un1 un1Var = (un1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un1Var.k = kl4.z(f3, f4, floatValue2, f4);
                un1Var.l = kl4.z(f, f2, floatValue2, f2);
                un1Var.a.a(f3, f, false);
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a25 a25Var = ((es3) ((ds3) obj).b).a;
                a25Var.d = kl4.z(f3, f4, floatValue3, f4);
                a25Var.i = kl4.z(f, f2, floatValue3, f2);
                return;
            case 3:
                s sVar = (s) obj;
                csd csdVar = sVar.K;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.O2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.y.setFlashK(view.getAlpha());
                ChatActivityEnterView.s9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.t9;
                if (weakReference != null) {
                    chatActivityEnterView = (ChatActivityEnterView) weakReference.get();
                } else {
                    chatActivityEnterView = null;
                }
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.U2();
                }
                for (int i = 0; i < csdVar.getChildCount(); i++) {
                    View childAt = csdVar.getChildAt(i);
                    if (childAt.getBackground() instanceof eo0) {
                        ((eo0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                eo0 eo0Var = sVar.P2;
                if (eo0Var != null) {
                    eo0Var.updateColors();
                }
                sVar.R1.invalidate();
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
                ve1 ve1Var = (ve1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c6a c6aVar = ve1Var.a;
                c6aVar.setScaleX(an.V1(f4, f3, floatValue5));
                c6aVar.setScaleY(an.V1(f4, f3, floatValue5));
                c6aVar.setTranslationX(f2 * floatValue5);
                c6aVar.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                c6aVar.setAlpha(f5);
                ve1Var.s = f5;
                ve1Var.invalidate();
                return;
        }
    }
}
