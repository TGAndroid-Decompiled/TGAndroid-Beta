package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class tw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final float b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tw1(du5 du5Var, in8 in8Var, u11 u11Var, float f) {
        this.c = du5Var;
        this.d = in8Var;
        this.e = u11Var;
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
                b02 b02Var = (b02) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.Y7;
                int i2 = (chatActivityEnterView.M5 > 0.0f ? 1 : (chatActivityEnterView.M5 == 0.0f ? 0 : -1));
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (i2 != 0) {
                    if (chatActivityEnterView.M5 != 0.0f) {
                        f = (float) (AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5);
                    } else {
                        f = chatActivityEnterView.T5;
                    }
                    floatValue = Math.max(floatValue, (f / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.T5 = floatValue;
                float interpolation = j63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i3 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                b02Var.w = interpolation;
                b02Var.x = i3;
                b02Var.invalidate();
                double radians = Math.toRadians(b02Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f2;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f2;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    b02Var.y = min;
                    b02Var.invalidate();
                    chatActivityEnterView.s(min);
                    if (!chatActivityEnterView.Y5) {
                        chatActivityEnterView.Y5 = true;
                        chatActivityEnterView.F2(true);
                    }
                }
                recordCircle.invalidate();
                return;
            default:
                u11 u11Var = (u11) obj;
                eh9 eh9Var = ((du5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s78 s78Var = new s78(new in8[]{(in8) obj2});
                u11Var.getClass();
                if (u11Var instanceof q11) {
                    currentColor = -1;
                } else {
                    currentColor = eh9Var.getCurrentColor();
                }
                s78Var.c = currentColor;
                s78Var.d = floatValue2 * f2;
                s78Var.e = u11Var;
                u38 painting = eh9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new u27(painting, s78Var, true, true, null, (byte) 1));
                    return;
                }
                return;
        }
    }

    public tw1(ChatActivityEnterView chatActivityEnterView, b02 b02Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = b02Var;
        this.b = f;
        this.e = recordCircle;
    }
}
