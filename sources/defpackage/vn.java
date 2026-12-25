package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class vn implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public vn(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                co coVar = (co) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                coVar.lastDrawnCy = cn.V1(f4, f3, floatValue);
                coVar.lastDrawnCx = cn.V1(f2, f, floatValue);
                return;
            case 1:
                yn1 yn1Var = (yn1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn1Var.k = pl4.z(f3, f4, floatValue2, f4);
                yn1Var.l = pl4.z(f, f2, floatValue2, f2);
                yn1Var.a.a(f3, f, false);
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e25 e25Var = ((is3) ((hs3) obj).b).a;
                e25Var.d = pl4.z(f3, f4, floatValue3, f4);
                e25Var.i = pl4.z(f, f2, floatValue3, f2);
                return;
            case 3:
                s sVar = (s) obj;
                r7c r7cVar = sVar.K;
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
                    chatActivityEnterView.V2();
                }
                for (int i = 0; i < r7cVar.getChildCount(); i++) {
                    View childAt = r7cVar.getChildAt(i);
                    if (childAt.getBackground() instanceof ho0) {
                        ((ho0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                ho0 ho0Var = sVar.P2;
                if (ho0Var != null) {
                    ho0Var.updateColors();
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
                ze1 ze1Var = (ze1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k5a k5aVar = ze1Var.a;
                k5aVar.setScaleX(cn.V1(f4, f3, floatValue5));
                k5aVar.setScaleY(cn.V1(f4, f3, floatValue5));
                k5aVar.setTranslationX(f2 * floatValue5);
                k5aVar.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                k5aVar.setAlpha(f5);
                ze1Var.s = f5;
                ze1Var.invalidate();
                return;
        }
    }
}
