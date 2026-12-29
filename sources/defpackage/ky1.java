package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ky1 implements ok {
    public final ChatActivityEnterView a;

    public ky1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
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
        lc9 lc9Var = chatActivityEnterView.k1;
        if (lc9Var != null) {
            lc9Var.setRotation(0.0f);
            lc9 lc9Var2 = chatActivityEnterView.k1;
            lc9Var2.setPivotX(lc9Var2.getWidth() / 2.0f);
            lc9 lc9Var3 = chatActivityEnterView.k1;
            lc9Var3.setPivotY(lc9Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.k1.getAnimatedDrawable() == chatActivityEnterView.G5) {
                chatActivityEnterView.k1.setProgress(0.0f);
            }
        }
        bz1 bz1Var = chatActivityEnterView.D5;
        chatActivityEnterView.D5 = null;
        if (bz1Var != null) {
            bz1Var.run();
        }
    }
}
