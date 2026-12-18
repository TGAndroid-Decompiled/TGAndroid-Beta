package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nz1 implements ck {
    public final ChatActivityEnterView a;

    public nz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        this.a.H1(z, i, i2, 0L, true);
    }

    public final void a() {
        AnimatorSet animatorSet;
        float f = ChatActivityEnterView.j9;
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
        ei9 ei9Var = chatActivityEnterView.k1;
        if (ei9Var != null) {
            ei9Var.setRotation(0.0f);
            ei9 ei9Var2 = chatActivityEnterView.k1;
            ei9Var2.setPivotX(ei9Var2.getWidth() / 2.0f);
            ei9 ei9Var3 = chatActivityEnterView.k1;
            ei9Var3.setPivotY(ei9Var3.getHeight() / 2.0f);
            if (chatActivityEnterView.k1.getAnimatedDrawable() == chatActivityEnterView.G5) {
                chatActivityEnterView.k1.setProgress(0.0f);
            }
        }
        e02 e02Var = chatActivityEnterView.D5;
        chatActivityEnterView.D5 = null;
        if (e02Var != null) {
            e02Var.run();
        }
    }
}
