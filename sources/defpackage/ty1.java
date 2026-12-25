package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ty1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final float b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ty1(l26 l26Var, ww8 ww8Var, t31 t31Var, float f) {
        this.c = l26Var;
        this.d = ww8Var;
        this.e = t31Var;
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
                d22 d22Var = (d22) obj2;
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
                float interpolation = k93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i2 = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                d22Var.w = interpolation;
                d22Var.x = i2;
                d22Var.invalidate();
                double radians = Math.toRadians(d22Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f2;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f2;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    d22Var.y = min;
                    d22Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.P2(true);
                    }
                }
                recordCircle.invalidate();
                return;
            default:
                t31 t31Var = (t31) obj;
                fr9 fr9Var = ((l26) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fh8 fh8Var = new fh8(new ww8[]{(ww8) obj2});
                t31Var.getClass();
                if (t31Var instanceof p31) {
                    currentColor = -1;
                } else {
                    currentColor = fr9Var.getCurrentColor();
                }
                fh8Var.c = currentColor;
                fh8Var.d = floatValue2 * f2;
                fh8Var.e = t31Var;
                hd8 painting = fr9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new hb7(painting, fh8Var, true, true, null, (byte) 1));
                    return;
                }
                return;
        }
    }

    public ty1(ChatActivityEnterView chatActivityEnterView, d22 d22Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = d22Var;
        this.b = f;
        this.e = recordCircle;
    }
}
