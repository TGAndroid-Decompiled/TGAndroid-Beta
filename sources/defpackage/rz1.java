package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rz1 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final FrameLayout c;

    public rz1(FrameLayout frameLayout, int i, byte b) {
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
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.m(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
                f44 f44Var = (f44) frameLayout;
                cv8 cv8Var = f44Var.r;
                if (b2 == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                cv8Var.setVisibility(i);
                TextView textView = f44Var.h;
                if (b2 == 2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                TextView textView2 = f44Var.n;
                if (b2 != 3) {
                    i3 = 8;
                }
                textView2.setVisibility(i3);
                return;
            default:
                xi5 xi5Var = (xi5) frameLayout;
                if (!xi5Var.c()) {
                    xi5Var.b(b2);
                }
                xi5Var.e0 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                f44 f44Var = (f44) this.c;
                f44Var.r.setVisibility(0);
                f44Var.h.setVisibility(0);
                f44Var.n.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
