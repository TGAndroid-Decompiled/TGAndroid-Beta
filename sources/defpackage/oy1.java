package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class oy1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public oy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        de2 I0;
        byte b = this.a;
        float f = 1.0f;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.M7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (chatActivityEnterView.v8 && (I0 = chatActivityEnterView.I0()) != null) {
                    I0.setInputBubbleExtraAlpha(1.0f);
                }
                chatActivityEnterView.invalidate();
                return;
            case 1:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.h8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.invalidate();
                return;
            case 2:
                float f4 = ChatActivityEnterView.s9;
                chatActivityEnterView.I7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.invalidate();
                return;
            case 3:
                float f5 = ChatActivityEnterView.s9;
                chatActivityEnterView.J7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                }
                chatActivityEnterView.invalidate();
                return;
            case 4:
                float f6 = ChatActivityEnterView.s9;
                chatActivityEnterView.K7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if (recordCircle2 != null) {
                    recordCircle2.invalidate();
                    return;
                }
                return;
            case 5:
                float f7 = ChatActivityEnterView.s9;
                chatActivityEnterView.L7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar = chatActivityEnterView.G2;
                if (lVar != null) {
                    lVar.invalidate();
                    return;
                }
                return;
            case 6:
                float f8 = ChatActivityEnterView.s9;
                chatActivityEnterView.J5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.r();
                return;
            case 7:
                float f9 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.R1 = floatValue;
                de2 I02 = chatActivityEnterView.I0();
                if (I02 != null) {
                    I02.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                rz1 rz1Var = chatActivityEnterView.i1;
                if (rz1Var != null) {
                    rz1Var.invalidate();
                    return;
                }
                return;
            case 8:
                float f10 = ChatActivityEnterView.s9;
                d02 d02Var = chatActivityEnterView.B2;
                if (d02Var != null) {
                    d02Var.setTranslationX(d02Var.a);
                    return;
                }
                return;
            case 9:
                float f11 = ChatActivityEnterView.s9;
                chatActivityEnterView.e2.invalidate();
                return;
            case 10:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.e2.invalidate();
                return;
            case 11:
                float f13 = ChatActivityEnterView.s9;
                chatActivityEnterView.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o12 o12Var = chatActivityEnterView.Y0;
                if (o12Var != null) {
                    o12Var.Y();
                    return;
                }
                return;
            case 12:
                float f14 = ChatActivityEnterView.s9;
                chatActivityEnterView.B2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                float f15 = ChatActivityEnterView.s9;
                d02 d02Var2 = chatActivityEnterView.B2;
                if (d02Var2 != null) {
                    d02Var2.setTranslationX(d02Var2.a);
                    return;
                }
                return;
            case 14:
                float f16 = ChatActivityEnterView.s9;
                chatActivityEnterView.U6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar2 = chatActivityEnterView.G2;
                if (lVar2 != null) {
                    lVar2.invalidate();
                }
                ChatActivityEnterView.RecordCircle recordCircle3 = chatActivityEnterView.F2;
                if (recordCircle3 != null) {
                    recordCircle3.invalidate();
                    return;
                }
                return;
            case 15:
                float f17 = ChatActivityEnterView.s9;
                chatActivityEnterView.F2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.g1) {
                    pm9 pm9Var = chatActivityEnterView.l1;
                    if (!chatActivityEnterView.M1) {
                        f = chatActivityEnterView.F2.getTransformToSeekbarProgressStep3();
                    }
                    pm9Var.setAlpha(f);
                    chatActivityEnterView.l1.invalidate();
                }
                chatActivityEnterView.d1();
                return;
            case 16:
                float f18 = ChatActivityEnterView.s9;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.o2.setScaleX(cn.V1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setScaleY(cn.V1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setAlpha(floatValue2);
                return;
            case 17:
                float f19 = ChatActivityEnterView.s9;
                chatActivityEnterView.x(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float f20 = ChatActivityEnterView.s9;
                chatActivityEnterView.X8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.z2();
                return;
        }
    }
}
