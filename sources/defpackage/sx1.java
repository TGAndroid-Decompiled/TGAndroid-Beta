package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
public final class sx1 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatActivityEnterView b;

    public sx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 5:
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.h3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.g3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.h3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.g3 = null;
                    return;
                }
                return;
            case 9:
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.h3 = null;
                    return;
                }
                return;
            case 10:
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.g3 = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                chatActivityEnterView.W0 = null;
                a02 a02Var = chatActivityEnterView.O3;
                if (a02Var != null) {
                    a02Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                chatActivityEnterView.z4.e();
                return;
            case 1:
                chatActivityEnterView.q4 = null;
                chatActivityEnterView.V0.setLayerType(0, null);
                return;
            case 2:
                chatActivityEnterView.q4 = null;
                chatActivityEnterView.V0.setLayerType(0, null);
                chatActivityEnterView.z4.e();
                return;
            case 3:
                chatActivityEnterView.c0.setVisibility(8);
                return;
            case 4:
                ux1 ux1Var = chatActivityEnterView.f1;
                if (ux1Var != null) {
                    ux1Var.setVisibility(8);
                }
                chatActivityEnterView.z1();
                wy1 wy1Var = chatActivityEnterView.F0;
                if (wy1Var != null) {
                    wy1Var.requestFocus();
                }
                chatActivityEnterView.X0();
                return;
            case 5:
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.e2.setVisibility(8);
                    chatActivityEnterView.h3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    chatActivityEnterView.Q0.setVisibility(8);
                    chatActivityEnterView.a1.setVisibility(8);
                    yx1 yx1Var = chatActivityEnterView.T0;
                    if (yx1Var != null) {
                        yx1Var.setVisibility(8);
                    }
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 7:
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.h3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    chatActivityEnterView.Q0.setVisibility(8);
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.a1.setVisibility(8);
                    chatActivityEnterView.T0.setVisibility(0);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 9:
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.h3 = null;
                    return;
                }
                return;
            case 10:
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    a aVar = chatActivityEnterView.a1;
                    if (aVar != null) {
                        aVar.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                cy1 cy1Var = chatActivityEnterView.c1;
                if (cy1Var != null) {
                    cy1Var.setScaleX(1.0f);
                    cy1Var.setScaleY(1.0f);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                cy1 cy1Var2 = chatActivityEnterView.c1;
                if (cy1Var2 != null) {
                    cy1Var2.setAlpha(1.0f);
                }
                a aVar2 = chatActivityEnterView.a1;
                if (aVar2 != null) {
                    aVar2.setAlpha(1.0f);
                    return;
                }
                return;
        }
    }
}
