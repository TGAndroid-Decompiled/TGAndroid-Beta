package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class iy1 implements hk {
    public final ChatActivityEnterView a;

    public iy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.f8;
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
        t49 t49Var = chatActivityEnterView.h1;
        if (t49Var != null) {
            t49Var.setRotation(0.0f);
            t49 t49Var2 = chatActivityEnterView.h1;
            t49Var2.setPivotX(t49Var2.getWidth() / 2.0f);
            t49 t49Var3 = chatActivityEnterView.h1;
            t49Var3.setPivotY(t49Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        zy1 zy1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (zy1Var != null) {
            zy1Var.run();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        this.a.H1(z, i, i2, 0L, true);
    }
}
