package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class f12 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ChatActivityEnterView f;

    public f12(ChatActivityEnterView chatActivityEnterView, boolean z, float f, float f2, float f3, float f4) {
        this.f = chatActivityEnterView;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.f;
        boolean z = this.a;
        if (z) {
            float f2 = ChatActivityEnterView.s9;
            chatActivityEnterView.k0();
        }
        iqa iqaVar = chatActivityEnterView.t0;
        if (iqaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            iqaVar.setVisibility(i);
            chatActivityEnterView.t0.setAlpha(this.d);
            chatActivityEnterView.t0.setTranslationX(this.e);
            f = chatActivityEnterView.t0.getTranslationX();
        } else {
            f = 0.0f;
        }
        chatActivityEnterView.U0.setTranslationX(f);
        chatActivityEnterView.K = f;
        chatActivityEnterView.I2();
        chatActivityEnterView.requestLayout();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        if (!this.a) {
            ChatActivityEnterView chatActivityEnterView = this.f;
            iqa iqaVar = chatActivityEnterView.t0;
            if (iqaVar != null) {
                iqaVar.setVisibility(8);
            }
            chatActivityEnterView.U0.setTranslationX(0.0f);
            chatActivityEnterView.K = 0.0f;
            chatActivityEnterView.I2();
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        float f;
        boolean z = this.a;
        ChatActivityEnterView chatActivityEnterView = this.f;
        if (z) {
            float f2 = ChatActivityEnterView.s9;
            chatActivityEnterView.k0();
            chatActivityEnterView.t0.setVisibility(0);
        }
        iqa iqaVar = chatActivityEnterView.t0;
        if (iqaVar != null) {
            iqaVar.setAlpha(this.b);
            chatActivityEnterView.t0.setTranslationX(this.c);
            f = chatActivityEnterView.t0.getTranslationX();
        } else {
            f = 0.0f;
        }
        chatActivityEnterView.U0.setTranslationX(f);
        chatActivityEnterView.K = f;
        chatActivityEnterView.I2();
        yr0 yr0Var = chatActivityEnterView.p0;
        if (yr0Var != null && yr0Var.getTag() == null) {
            chatActivityEnterView.F0.clear();
        }
    }
}
