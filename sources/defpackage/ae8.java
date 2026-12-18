package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class ae8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final me8 b;

    public ae8(me8 me8Var, byte b) {
        this.a = b;
        this.b = me8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        me8 me8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me8Var.e0 = floatValue;
                me8Var.h(floatValue);
                me8Var.setAlpha(me8Var.e0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = me8Var.e;
                b6Var.setScaleX(cm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(cm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(cm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = me8Var.x;
                textView.setScaleX(cm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(cm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(cm.U1(1.0f, 0.0f, floatValue2));
                me8Var.s.setAlpha(cm.U1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
