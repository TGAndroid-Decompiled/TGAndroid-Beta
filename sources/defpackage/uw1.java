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

    public uw1(rw5 rw5Var, hp8 hp8Var, n21 n21Var, float f) {
        this.c = rw5Var;
        this.d = hp8Var;
        this.e = n21Var;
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
                d02 d02Var = (d02) obj2;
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
                float interpolation = h63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i2 = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                d02Var.w = interpolation;
                d02Var.x = i2;
                d02Var.invalidate();
                double radians = Math.toRadians(d02Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f2;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f2;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    d02Var.y = min;
                    d02Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.O2(true);
                    }
                }
                recordCircle.invalidate();
                return;
            default:
                n21 n21Var = (n21) obj;
                ui9 ui9Var = ((rw5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ca8 ca8Var = new ca8(new hp8[]{(hp8) obj2});
                n21Var.getClass();
                if (n21Var instanceof j21) {
                    currentColor = -1;
                } else {
                    currentColor = ui9Var.getCurrentColor();
                }
                ca8Var.c = currentColor;
                ca8Var.d = floatValue2 * f2;
                ca8Var.e = n21Var;
                i68 painting = ui9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new r47(painting, ca8Var, true, true, null, (byte) 1));
                    return;
                }
                return;
        }
    }

    public uw1(ChatActivityEnterView chatActivityEnterView, d02 d02Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = d02Var;
        this.b = f;
        this.e = recordCircle;
    }
}
