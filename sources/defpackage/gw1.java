package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final float b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gw1(at5 at5Var, ll8 ll8Var, h11 h11Var, float f) {
        this.c = at5Var;
        this.d = ll8Var;
        this.e = h11Var;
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
                oz1 oz1Var = (oz1) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.X7;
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
                float interpolation = q53.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i3 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                oz1Var.w = interpolation;
                oz1Var.x = i3;
                oz1Var.invalidate();
                double radians = Math.toRadians(oz1Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f2;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f2;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    oz1Var.y = min;
                    oz1Var.invalidate();
                    chatActivityEnterView.s(min);
                }
                recordCircle.invalidate();
                return;
            default:
                h11 h11Var = (h11) obj;
                jf9 jf9Var = ((at5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t58 t58Var = new t58(new ll8[]{(ll8) obj2});
                h11Var.getClass();
                if (h11Var instanceof d11) {
                    currentColor = -1;
                } else {
                    currentColor = jf9Var.getCurrentColor();
                }
                t58Var.c = currentColor;
                t58Var.d = floatValue2 * f2;
                t58Var.e = h11Var;
                w18 painting = jf9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new p17(painting, t58Var, true, true, null, (byte) 1));
                    return;
                }
                return;
        }
    }

    public gw1(ChatActivityEnterView chatActivityEnterView, oz1 oz1Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = oz1Var;
        this.b = f;
        this.e = recordCircle;
    }
}
