package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final float b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sv1(jt5 jt5Var, fm8 fm8Var, c21 c21Var, float f) {
        this.c = jt5Var;
        this.d = fm8Var;
        this.e = c21Var;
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
                az1 az1Var = (az1) obj2;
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
                float interpolation = t43.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i2 = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                az1Var.w = interpolation;
                az1Var.x = i2;
                az1Var.invalidate();
                double radians = Math.toRadians(az1Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f2;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f2;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    az1Var.y = min;
                    az1Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.Q2(true);
                    }
                }
                recordCircle.invalidate();
                return;
            default:
                c21 c21Var = (c21) obj;
                cf9 cf9Var = ((jt5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e78 e78Var = new e78(new fm8[]{(fm8) obj2});
                c21Var.getClass();
                if (c21Var instanceof y11) {
                    currentColor = -1;
                } else {
                    currentColor = cf9Var.getCurrentColor();
                }
                e78Var.c = currentColor;
                e78Var.d = floatValue2 * f2;
                e78Var.e = c21Var;
                q38 painting = cf9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new d27(painting, e78Var, true, true, null, (byte) 1));
                    return;
                }
                return;
        }
    }

    public sv1(ChatActivityEnterView chatActivityEnterView, az1 az1Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = az1Var;
        this.b = f;
        this.e = recordCircle;
    }
}
