package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class iy1 implements bk {
    public final ChatActivityEnterView a;

    public iy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        this.a.F1(z, i, i2, 0L, true);
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.V7;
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
        fd9 fd9Var = chatActivityEnterView.h1;
        if (fd9Var != null) {
            fd9Var.setRotation(0.0f);
            fd9 fd9Var2 = chatActivityEnterView.h1;
            fd9Var2.setPivotX(fd9Var2.getWidth() / 2.0f);
            fd9 fd9Var3 = chatActivityEnterView.h1;
            fd9Var3.setPivotY(fd9Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        dz1 dz1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (dz1Var != null) {
            dz1Var.run();
        }
    }
}
