package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ty1 implements bk {
    public final ChatActivityEnterView a;

    public ty1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        this.a.E1(z, i, i2, 0L, true);
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.C5 && (animatorSet = chatActivityEnterView.B5) != null) {
            chatActivityEnterView.C5 = true;
            chatActivityEnterView.B5 = null;
            animatorSet.start();
        }
        ValueAnimator valueAnimator = chatActivityEnterView.F5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        chatActivityEnterView.H5 = 0.0f;
        chatActivityEnterView.G5 = 0.0f;
        la9 la9Var = chatActivityEnterView.h1;
        if (la9Var != null) {
            la9Var.setRotation(0.0f);
            la9 la9Var2 = chatActivityEnterView.h1;
            la9Var2.setPivotX(la9Var2.getWidth() / 2.0f);
            la9 la9Var3 = chatActivityEnterView.h1;
            la9Var3.setPivotY(la9Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        kz1 kz1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (kz1Var != null) {
            kz1Var.run();
        }
    }
}
