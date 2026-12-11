package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class py1 implements ak {
    public final ChatActivityEnterView a;

    public py1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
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
        ca9 ca9Var = chatActivityEnterView.h1;
        if (ca9Var != null) {
            ca9Var.setRotation(0.0f);
            ca9 ca9Var2 = chatActivityEnterView.h1;
            ca9Var2.setPivotX(ca9Var2.getWidth() / 2.0f);
            ca9 ca9Var3 = chatActivityEnterView.h1;
            ca9Var3.setPivotY(ca9Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        gz1 gz1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (gz1Var != null) {
            gz1Var.run();
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        this.a.E1(z, i, i2, 0L, true);
    }
}
