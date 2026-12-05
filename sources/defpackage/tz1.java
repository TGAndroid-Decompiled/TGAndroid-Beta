package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class tz1 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final FrameLayout c;

    public tz1(FrameLayout frameLayout, int i, byte b) {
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
                zz1 zz1Var = chatActivityEnterView.O3;
                if (zz1Var != null) {
                    zz1Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
                k34 k34Var = (k34) frameLayout;
                dr8 dr8Var = k34Var.r;
                if (b2 == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                dr8Var.setVisibility(i);
                TextView textView = k34Var.h;
                if (b2 == 2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                TextView textView2 = k34Var.n;
                if (b2 != 3) {
                    i3 = 8;
                }
                textView2.setVisibility(i3);
                return;
            default:
                cg5 cg5Var = (cg5) frameLayout;
                if (!cg5Var.c()) {
                    cg5Var.b(b2);
                }
                cg5Var.e0 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                k34 k34Var = (k34) this.c;
                k34Var.r.setVisibility(0);
                k34Var.h.setVisibility(0);
                k34Var.n.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
