package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
public final class ty1 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatActivityEnterView b;

    public ty1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 5:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    return;
                }
                return;
            case 9:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            case 10:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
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
                chatActivityEnterView.Z0 = null;
                c12 c12Var = chatActivityEnterView.R3;
                if (c12Var != null) {
                    c12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                chatActivityEnterView.C4.e();
                return;
            case 1:
                chatActivityEnterView.t4 = null;
                chatActivityEnterView.Y0.setLayerType(0, null);
                return;
            case 2:
                chatActivityEnterView.t4 = null;
                chatActivityEnterView.Y0.setLayerType(0, null);
                chatActivityEnterView.C4.e();
                return;
            case 3:
                chatActivityEnterView.f0.setVisibility(8);
                return;
            case 4:
                vy1 vy1Var = chatActivityEnterView.i1;
                if (vy1Var != null) {
                    vy1Var.setVisibility(8);
                }
                chatActivityEnterView.C1();
                yz1 yz1Var = chatActivityEnterView.I0;
                if (yz1Var != null) {
                    yz1Var.requestFocus();
                }
                chatActivityEnterView.a1();
                return;
            case 5:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.h2.setVisibility(8);
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    chatActivityEnterView.T0.setVisibility(8);
                    chatActivityEnterView.d1.setVisibility(8);
                    zy1 zy1Var = chatActivityEnterView.W0;
                    if (zy1Var != null) {
                        zy1Var.setVisibility(8);
                    }
                    chatActivityEnterView.j3 = null;
                    chatActivityEnterView.n3 = (byte) 0;
                    return;
                }
                return;
            case 7:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    chatActivityEnterView.T0.setVisibility(8);
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.d1.setVisibility(8);
                    chatActivityEnterView.W0.setVisibility(0);
                    chatActivityEnterView.j3 = null;
                    chatActivityEnterView.n3 = (byte) 0;
                    return;
                }
                return;
            case 9:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            case 10:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.j3 = null;
                    chatActivityEnterView.n3 = (byte) 0;
                    a aVar = chatActivityEnterView.d1;
                    if (aVar != null) {
                        aVar.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ez1 ez1Var = chatActivityEnterView.f1;
                if (ez1Var != null) {
                    ez1Var.setScaleX(1.0f);
                    ez1Var.setScaleY(1.0f);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                ez1 ez1Var2 = chatActivityEnterView.f1;
                if (ez1Var2 != null) {
                    ez1Var2.setAlpha(1.0f);
                }
                a aVar2 = chatActivityEnterView.d1;
                if (aVar2 != null) {
                    aVar2.setAlpha(1.0f);
                    return;
                }
                return;
            case 13:
                if (!chatActivityEnterView.z7 && chatActivityEnterView.D7 <= 0.001f && chatActivityEnterView.A7 <= 0.001f) {
                    chatActivityEnterView.U2();
                    return;
                }
                return;
            default:
                if (chatActivityEnterView.E7 <= 0.001f) {
                    chatActivityEnterView.U2();
                    return;
                }
                return;
        }
    }
}
