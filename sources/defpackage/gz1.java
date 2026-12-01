package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gz1 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final FrameLayout c;

    public gz1(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        byte b2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) frameLayout;
                if (b2 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                chatActivityEnterView.w2.setTranslationY(0.0f);
                chatActivityEnterView.w2.setVisibility(8);
                chatActivityEnterView.z4.e();
                mz1 mz1Var = chatActivityEnterView.O3;
                if (mz1Var != null) {
                    mz1Var.o(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
                p24 p24Var = (p24) frameLayout;
                ep8 ep8Var = p24Var.r;
                if (b2 == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                ep8Var.setVisibility(i);
                TextView textView = p24Var.h;
                if (b2 == 2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                TextView textView2 = p24Var.n;
                if (b2 != 3) {
                    i3 = 8;
                }
                textView2.setVisibility(i3);
                return;
            default:
                af5 af5Var = (af5) frameLayout;
                if (!af5Var.c()) {
                    af5Var.b(b2);
                }
                af5Var.e0 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                p24 p24Var = (p24) this.c;
                p24Var.r.setVisibility(0);
                p24Var.h.setVisibility(0);
                p24Var.n.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
