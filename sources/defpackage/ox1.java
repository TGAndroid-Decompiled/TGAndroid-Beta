package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ox1 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final FrameLayout c;

    public ox1(FrameLayout frameLayout, int i, byte b) {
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
                    chatActivityEnterView.s3 = 0;
                }
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.z2.setTranslationY(0.0f);
                chatActivityEnterView.z2.setVisibility(8);
                chatActivityEnterView.C4.e();
                yz1 yz1Var = chatActivityEnterView.R3;
                if (yz1Var != null) {
                    yz1Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
                m44 m44Var = (m44) frameLayout;
                ct8 ct8Var = m44Var.r;
                if (b2 == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                ct8Var.setVisibility(i);
                TextView textView = m44Var.h;
                if (b2 == 2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                TextView textView2 = m44Var.n;
                if (b2 != 3) {
                    i3 = 8;
                }
                textView2.setVisibility(i3);
                return;
            default:
                si5 si5Var = (si5) frameLayout;
                if (!si5Var.c()) {
                    si5Var.b(b2);
                }
                si5Var.h0 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                m44 m44Var = (m44) this.c;
                m44Var.r.setVisibility(0);
                m44Var.h.setVisibility(0);
                m44Var.n.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
