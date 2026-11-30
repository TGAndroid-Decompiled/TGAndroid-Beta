package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
public final class sw1 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatActivityEnterView b;

    public sw1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                az1 az1Var = chatActivityEnterView.O3;
                if (az1Var != null) {
                    az1Var.o(0.0f);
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
                uw1 uw1Var = chatActivityEnterView.f1;
                if (uw1Var != null) {
                    uw1Var.setVisibility(8);
                }
                chatActivityEnterView.A1();
                wx1 wx1Var = chatActivityEnterView.F0;
                if (wx1Var != null) {
                    wx1Var.requestFocus();
                }
                chatActivityEnterView.Y0();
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
                    yw1 yw1Var = chatActivityEnterView.T0;
                    if (yw1Var != null) {
                        yw1Var.setVisibility(8);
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
                cx1 cx1Var = chatActivityEnterView.c1;
                if (cx1Var != null) {
                    cx1Var.setScaleX(1.0f);
                    cx1Var.setScaleY(1.0f);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                cx1 cx1Var2 = chatActivityEnterView.c1;
                if (cx1Var2 != null) {
                    cx1Var2.setAlpha(1.0f);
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
