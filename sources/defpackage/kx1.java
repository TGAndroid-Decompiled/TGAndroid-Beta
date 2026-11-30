package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class kx1 implements hj {
    public final ChatActivityEnterView a;

    public kx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.X7;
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
        s59 s59Var = chatActivityEnterView.h1;
        if (s59Var != null) {
            s59Var.setRotation(0.0f);
            s59 s59Var2 = chatActivityEnterView.h1;
            s59Var2.setPivotX(s59Var2.getWidth() / 2.0f);
            s59 s59Var3 = chatActivityEnterView.h1;
            s59Var3.setPivotY(s59Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        gy1 gy1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (gy1Var != null) {
            gy1Var.run();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        this.a.F1(z, i, i2, 0L, true);
    }
}
