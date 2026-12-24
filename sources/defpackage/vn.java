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
                ao1 ao1Var = (ao1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ao1Var.k = rl4.z(f3, f4, floatValue2, f4);
                ao1Var.l = rl4.z(f, f2, floatValue2, f2);
                ao1Var.a.a(f3, f, false);
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g25 g25Var = ((ks3) ((js3) obj).b).a;
                g25Var.d = rl4.z(f3, f4, floatValue3, f4);
                g25Var.i = rl4.z(f, f2, floatValue3, f2);
                return;
            case 3:
                s sVar = (s) obj;
                z8c z8cVar = sVar.K;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.I2;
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
                for (int i = 0; i < z8cVar.getChildCount(); i++) {
                    View childAt = z8cVar.getChildAt(i);
                    if (childAt.getBackground() instanceof io0) {
                        ((io0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                io0 io0Var = sVar.J2;
                if (io0Var != null) {
                    io0Var.updateColors();
                }
                sVar.O1.invalidate();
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
                bf1 bf1Var = (bf1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6a l6aVar = bf1Var.a;
                l6aVar.setScaleX(cn.V1(f4, f3, floatValue5));
                l6aVar.setScaleY(cn.V1(f4, f3, floatValue5));
                l6aVar.setTranslationX(f2 * floatValue5);
                l6aVar.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                l6aVar.setAlpha(f5);
                bf1Var.s = f5;
                bf1Var.invalidate();
                return;
        }
    }
}
