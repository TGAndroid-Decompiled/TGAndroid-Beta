package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jy1 implements oj {
    public final ChatActivityEnterView a;

    public jy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.Y7;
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
        n79 n79Var = chatActivityEnterView.h1;
        if (n79Var != null) {
            n79Var.setRotation(0.0f);
            n79 n79Var2 = chatActivityEnterView.h1;
            n79Var2.setPivotX(n79Var2.getWidth() / 2.0f);
            n79 n79Var3 = chatActivityEnterView.h1;
            n79Var3.setPivotY(n79Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        fz1 fz1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (fz1Var != null) {
            fz1Var.run();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        this.a.F1(z, i, i2, 0L, true);
    }
}
