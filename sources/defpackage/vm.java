package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class vm implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public vm(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                cn cnVar = (cn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cnVar.lastDrawnCy = cm.U1(f4, f3, floatValue);
                cnVar.lastDrawnCx = cm.U1(f2, f, floatValue);
                return;
            case 1:
                cn1 cn1Var = (cn1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cn1Var.k = nk4.z(f3, f4, floatValue2, f4);
                cn1Var.l = nk4.z(f, f2, floatValue2, f2);
                cn1Var.a.a(f3, f, false);
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b15 b15Var = ((gr3) ((fr3) obj).b).a;
                b15Var.d = nk4.z(f3, f4, floatValue3, f4);
                b15Var.i = nk4.z(f, f2, floatValue3, f2);
                return;
            case 3:
                s sVar = (s) obj;
                y6c y6cVar = sVar.K;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.I2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.y.setFlashK(view.getAlpha());
                ChatActivityEnterView.j9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.k9;
                if (weakReference != null) {
                    chatActivityEnterView = (ChatActivityEnterView) weakReference.get();
                } else {
                    chatActivityEnterView = null;
                }
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.O2();
                }
                for (int i = 0; i < y6cVar.getChildCount(); i++) {
                    View childAt = y6cVar.getChildAt(i);
                    if (childAt.getBackground() instanceof hn0) {
                        ((hn0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                hn0 hn0Var = sVar.J2;
                if (hn0Var != null) {
                    hn0Var.updateColors();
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
                be1 be1Var = (be1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4a w4aVar = be1Var.a;
                w4aVar.setScaleX(cm.U1(f4, f3, floatValue5));
                w4aVar.setScaleY(cm.U1(f4, f3, floatValue5));
                w4aVar.setTranslationX(f2 * floatValue5);
                w4aVar.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                w4aVar.setAlpha(f5);
                be1Var.s = f5;
                be1Var.invalidate();
                return;
        }
    }
}
