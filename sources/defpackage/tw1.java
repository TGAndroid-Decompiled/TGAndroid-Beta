package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class tw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public tw1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                int i = ChatActivityEnterView.f8;
                chatActivityEnterView.G5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.p();
                return;
            case 1:
                int i2 = ChatActivityEnterView.f8;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.O1 = floatValue;
                db2 G0 = chatActivityEnterView.G0();
                if (G0 != null) {
                    G0.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                sx1 sx1Var = chatActivityEnterView.f1;
                if (sx1Var != null) {
                    sx1Var.invalidate();
                    return;
                }
                return;
            case 2:
                int i3 = ChatActivityEnterView.f8;
                dy1 dy1Var = chatActivityEnterView.y2;
                if (dy1Var != null) {
                    dy1Var.setTranslationX(dy1Var.a);
                    return;
                }
                return;
            case 3:
                int i4 = ChatActivityEnterView.f8;
                chatActivityEnterView.b2.invalidate();
                return;
            case 4:
                int i5 = ChatActivityEnterView.f8;
                chatActivityEnterView.b2.invalidate();
                return;
            case 5:
                int i6 = ChatActivityEnterView.f8;
                chatActivityEnterView.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    mz1Var.Z();
                    return;
                }
                return;
            case 6:
                int i7 = ChatActivityEnterView.f8;
                chatActivityEnterView.y2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                int i8 = ChatActivityEnterView.f8;
                dy1 dy1Var2 = chatActivityEnterView.y2;
                if (dy1Var2 != null) {
                    dy1Var2.setTranslationX(dy1Var2.a);
                    return;
                }
                return;
            case 8:
                int i9 = ChatActivityEnterView.f8;
                chatActivityEnterView.U6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
                int i10 = ChatActivityEnterView.f8;
                chatActivityEnterView.C2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.d1) {
                    m89 m89Var = chatActivityEnterView.i1;
                    if (!chatActivityEnterView.J1) {
                        f = chatActivityEnterView.C2.getTransformToSeekbarProgressStep3();
                    }
                    m89Var.setAlpha(f);
                    chatActivityEnterView.i1.invalidate();
                }
                chatActivityEnterView.Z0();
                return;
            case 10:
                int i11 = ChatActivityEnterView.f8;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.l2.setScaleX(hm.R1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setScaleY(hm.R1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setAlpha(floatValue2);
                return;
            case 11:
                int i12 = ChatActivityEnterView.f8;
                chatActivityEnterView.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                int i13 = ChatActivityEnterView.f8;
                chatActivityEnterView.K7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.w2();
                return;
        }
    }
}
