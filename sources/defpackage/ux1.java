package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ux1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final float b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ux1(i16 i16Var, jw8 jw8Var, v21 v21Var, float f) {
        this.c = i16Var;
        this.d = jw8Var;
        this.e = v21Var;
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
                i12 i12Var = (i12) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                float f3 = ChatActivityEnterView.j9;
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
                float interpolation = i83.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i2 = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                i12Var.w = interpolation;
                i12Var.x = i2;
                i12Var.invalidate();
                double radians = Math.toRadians(i12Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f2;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f2;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    i12Var.y = min;
                    i12Var.invalidate();
                    chatActivityEnterView.t(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.I2(true);
                    }
                }
                recordCircle.invalidate();
                return;
            default:
                v21 v21Var = (v21) obj;
                nq9 nq9Var = ((i16) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg8 tg8Var = new tg8(new jw8[]{(jw8) obj2});
                v21Var.getClass();
                if (v21Var instanceof r21) {
                    currentColor = -1;
                } else {
                    currentColor = nq9Var.getCurrentColor();
                }
                tg8Var.c = currentColor;
                tg8Var.d = floatValue2 * f2;
                tg8Var.e = v21Var;
                sc8 painting = nq9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new ka7(painting, tg8Var, true, true, null, (byte) 1));
                    return;
                }
                return;
        }
    }

    public ux1(ChatActivityEnterView chatActivityEnterView, i12 i12Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = i12Var;
        this.b = f;
        this.e = recordCircle;
    }
}
