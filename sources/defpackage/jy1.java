package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jy1 implements ok {
    public final ChatActivityEnterView a;

    public jy1(ChatActivityEnterView chatActivityEnterView) {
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
        sa9 sa9Var = chatActivityEnterView.k1;
        if (sa9Var != null) {
            sa9Var.setRotation(0.0f);
            sa9 sa9Var2 = chatActivityEnterView.k1;
            sa9Var2.setPivotX(sa9Var2.getWidth() / 2.0f);
            sa9 sa9Var3 = chatActivityEnterView.k1;
            sa9Var3.setPivotY(sa9Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.k1.getAnimatedDrawable() == chatActivityEnterView.G5) {
                chatActivityEnterView.k1.setProgress(0.0f);
            }
        }
        az1 az1Var = chatActivityEnterView.D5;
        chatActivityEnterView.D5 = null;
        if (az1Var != null) {
            az1Var.run();
        }
    }
}
