package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;
    public final Object e;

    public uw1(tw5 tw5Var, zq8 zq8Var, o21 o21Var, float f) {
        this.c = tw5Var;
        this.d = zq8Var;
        this.e = o21Var;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        int currentColor;
        byte b = this.a;
        float f2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                e02 e02Var = (e02) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                float f3 = ChatActivityEnterView.s9;
                int i = (chatActivityEnterView.P5 > 0.0f ? 1 : (chatActivityEnterView.P5 == 0.0f ? 0 : -1));
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (i != 0) {
                    if (chatActivityEnterView.P5 != 0.0f) {
                        f = (float) (AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5);
                    } else {
                        f = chatActivityEnterView.W5;
                    }
                    floatValue = Math.max(floatValue, (f / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.W5 = floatValue;
                float interpolation = i63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i2 = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                e02Var.w = interpolation;
                e02Var.x = i2;
                e02Var.invalidate();
                double radians = Math.toRadians(e02Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f2;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f2;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    e02Var.y = min;
                    e02Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.O2(true);
                    }
                }
                recordCircle.invalidate();
                return;
            default:
                o21 o21Var = (o21) obj;
                mk9 mk9Var = ((tw5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ub8 ub8Var = new ub8(new zq8[]{(zq8) obj2});
                o21Var.getClass();
                if (o21Var instanceof k21) {
                    currentColor = -1;
                } else {
                    currentColor = mk9Var.getCurrentColor();
                }
                ub8Var.c = currentColor;
                ub8Var.d = floatValue2 * f2;
                ub8Var.e = o21Var;
                a88 painting = mk9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new a67(painting, ub8Var, true, true, null, (byte) 1));
                    return;
                }
                return;
        }
    }

    public uw1(ChatActivityEnterView chatActivityEnterView, e02 e02Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = e02Var;
        this.b = f;
        this.e = recordCircle;
    }
}
