package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class sw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public sw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = 1.0f;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                chatActivityEnterView.G5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.p();
                return;
            case 1:
                int i2 = ChatActivityEnterView.Y7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.O1 = floatValue;
                ob2 G0 = chatActivityEnterView.G0();
                if (G0 != null) {
                    G0.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                tx1 tx1Var = chatActivityEnterView.f1;
                if (tx1Var != null) {
                    tx1Var.invalidate();
                    return;
                }
                return;
            case 2:
                int i3 = ChatActivityEnterView.Y7;
                ey1 ey1Var = chatActivityEnterView.y2;
                if (ey1Var != null) {
                    ey1Var.setTranslationX(ey1Var.a);
                    return;
                }
                return;
            case 3:
                int i4 = ChatActivityEnterView.Y7;
                chatActivityEnterView.b2.invalidate();
                return;
            case 4:
                int i5 = ChatActivityEnterView.Y7;
                chatActivityEnterView.b2.invalidate();
                return;
            case 5:
                int i6 = ChatActivityEnterView.Y7;
                chatActivityEnterView.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null) {
                    oz1Var.Z();
                    return;
                }
                return;
            case 6:
                int i7 = ChatActivityEnterView.Y7;
                chatActivityEnterView.y2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                int i8 = ChatActivityEnterView.Y7;
                ey1 ey1Var2 = chatActivityEnterView.y2;
                if (ey1Var2 != null) {
                    ey1Var2.setTranslationX(ey1Var2.a);
                    return;
                }
                return;
            case 8:
                int i9 = ChatActivityEnterView.Y7;
                chatActivityEnterView.V6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar = chatActivityEnterView.D2;
                if (lVar != null) {
                    lVar.invalidate();
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 9:
                int i10 = ChatActivityEnterView.Y7;
                chatActivityEnterView.C2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.d1) {
                    fb9 fb9Var = chatActivityEnterView.i1;
                    if (!chatActivityEnterView.J1) {
                        f = chatActivityEnterView.C2.getTransformToSeekbarProgressStep3();
                    }
                    fb9Var.setAlpha(f);
                    chatActivityEnterView.i1.invalidate();
                }
                chatActivityEnterView.Y0();
                return;
            case 10:
                int i11 = ChatActivityEnterView.Y7;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.l2.setScaleX(ol.S1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setScaleY(ol.S1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setAlpha(floatValue2);
                return;
            case 11:
                int i12 = ChatActivityEnterView.Y7;
                chatActivityEnterView.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                int i13 = ChatActivityEnterView.Y7;
                chatActivityEnterView.D7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.s2();
                return;
        }
    }
}
