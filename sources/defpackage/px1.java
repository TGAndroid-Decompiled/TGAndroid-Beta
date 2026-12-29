package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class px1 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final FrameLayout c;

    public px1(FrameLayout frameLayout, int i, byte b) {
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
                zz1 zz1Var = chatActivityEnterView.R3;
                if (zz1Var != null) {
                    zz1Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
                n44 n44Var = (n44) frameLayout;
                uu8 uu8Var = n44Var.r;
                if (b2 == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                uu8Var.setVisibility(i);
                TextView textView = n44Var.h;
                if (b2 == 2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                TextView textView2 = n44Var.n;
                if (b2 != 3) {
                    i3 = 8;
                }
                textView2.setVisibility(i3);
                return;
            default:
                ui5 ui5Var = (ui5) frameLayout;
                if (!ui5Var.c()) {
                    ui5Var.b(b2);
                }
                ui5Var.h0 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                n44 n44Var = (n44) this.c;
                n44Var.r.setVisibility(0);
                n44Var.h.setVisibility(0);
                n44Var.n.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
