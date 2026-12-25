package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class j02 implements cl {
    public final ChatActivityEnterView a;

    public j02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        this.a.L1(z, i, i2, 0L, true);
    }

    public final void a() {
        AnimatorSet animatorSet;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.F5 && (animatorSet = chatActivityEnterView.E5) != null) {
            chatActivityEnterView.F5 = true;
            chatActivityEnterView.E5 = null;
            animatorSet.start();
        }
        ValueAnimator valueAnimator = chatActivityEnterView.I5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        chatActivityEnterView.K5 = 0.0f;
        chatActivityEnterView.J5 = 0.0f;
        yi9 yi9Var = chatActivityEnterView.k1;
        if (yi9Var != null) {
            yi9Var.setRotation(0.0f);
            yi9 yi9Var2 = chatActivityEnterView.k1;
            yi9Var2.setPivotX(yi9Var2.getWidth() / 2.0f);
            yi9 yi9Var3 = chatActivityEnterView.k1;
            yi9Var3.setPivotY(yi9Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.k1.getAnimatedDrawable() == chatActivityEnterView.G5) {
                chatActivityEnterView.k1.setProgress(0.0f);
            }
        }
        a12 a12Var = chatActivityEnterView.D5;
        chatActivityEnterView.D5 = null;
        if (a12Var != null) {
            a12Var.run();
        }
    }
}
