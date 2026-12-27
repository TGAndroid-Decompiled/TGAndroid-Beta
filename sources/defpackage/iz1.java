package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class iz1 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final FrameLayout c;

    public iz1(FrameLayout frameLayout, int i, byte b) {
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
                t12 t12Var = chatActivityEnterView.R3;
                if (t12Var != null) {
                    t12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
                b84 b84Var = (b84) frameLayout;
                n19 n19Var = b84Var.r;
                if (b2 == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                n19Var.setVisibility(i);
                TextView textView = b84Var.h;
                if (b2 == 2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                TextView textView2 = b84Var.n;
                if (b2 != 3) {
                    i3 = 8;
                }
                textView2.setVisibility(i3);
                return;
            default:
                do5 do5Var = (do5) frameLayout;
                if (!do5Var.c()) {
                    do5Var.b(b2);
                }
                do5Var.h0 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                b84 b84Var = (b84) this.c;
                b84Var.r.setVisibility(0);
                b84Var.h.setVisibility(0);
                b84Var.n.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
