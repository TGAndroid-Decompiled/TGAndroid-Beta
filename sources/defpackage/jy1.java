package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jy1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ChatActivityEnterView f;

    public jy1(ChatActivityEnterView chatActivityEnterView, boolean z, float f, float f2, float f3, float f4) {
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
            chatActivityEnterView.j0();
        }
        sba sbaVar = chatActivityEnterView.t0;
        if (sbaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            sbaVar.setVisibility(i);
            chatActivityEnterView.t0.setAlpha(this.d);
            chatActivityEnterView.t0.setTranslationX(this.e);
            f = chatActivityEnterView.t0.getTranslationX();
        } else {
            f = 0.0f;
        }
        chatActivityEnterView.U0.setTranslationX(f);
        chatActivityEnterView.K = f;
        chatActivityEnterView.J2();
        chatActivityEnterView.requestLayout();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        if (!this.a) {
            ChatActivityEnterView chatActivityEnterView = this.f;
            sba sbaVar = chatActivityEnterView.t0;
            if (sbaVar != null) {
                sbaVar.setVisibility(8);
            }
            chatActivityEnterView.U0.setTranslationX(0.0f);
            chatActivityEnterView.K = 0.0f;
            chatActivityEnterView.J2();
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        float f;
        boolean z = this.a;
        ChatActivityEnterView chatActivityEnterView = this.f;
        if (z) {
            float f2 = ChatActivityEnterView.s9;
            chatActivityEnterView.j0();
            chatActivityEnterView.t0.setVisibility(0);
        }
        sba sbaVar = chatActivityEnterView.t0;
        if (sbaVar != null) {
            sbaVar.setAlpha(this.b);
            chatActivityEnterView.t0.setTranslationX(this.c);
            f = chatActivityEnterView.t0.getTranslationX();
        } else {
            f = 0.0f;
        }
        chatActivityEnterView.U0.setTranslationX(f);
        chatActivityEnterView.K = f;
        chatActivityEnterView.J2();
        sq0 sq0Var = chatActivityEnterView.p0;
        if (sq0Var != null && sq0Var.getTag() == null) {
            chatActivityEnterView.F0.clear();
        }
    }
}
