package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class u82 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public u82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                g92 g92Var = chatAttachAlertPhotoLayout.h0;
                if (g92Var != null && g92Var.isFrontface()) {
                    i = 2131230933;
                } else {
                    i = 2131230934;
                }
                imageView.setImageResource(i);
                ObjectAnimator.ofFloat(imageView, View.SCALE_X, 1.0f).setDuration(100L).start();
                return;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                return;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                g92 g92Var2 = chatAttachAlertPhotoLayout.h0;
                if (g92Var2 != null) {
                    g92Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.j0();
                }
                g92 g92Var3 = chatAttachAlertPhotoLayout.h0;
                if (g92Var3 != null) {
                    g92Var3.setSystemUiVisibility(1028);
                }
                v82 v82Var = chatAttachAlertPhotoLayout.T;
                if (v82Var != null) {
                    v82Var.invalidate();
                    return;
                }
                return;
            default:
                lqd lqdVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                v82 v82Var2 = chatAttachAlertPhotoLayout.T;
                if (v82Var2 != null) {
                    v82Var2.invalidate();
                }
                g92 g92Var4 = chatAttachAlertPhotoLayout.h0;
                if (g92Var4 != null) {
                    g92Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                me meVar = chatAttachAlertPhotoLayout.y0;
                if (meVar != null) {
                    meVar.setVisibility(8);
                }
                if (lqdVar != null) {
                    lqdVar.setVisibility(8);
                    lqdVar.setTag(null);
                }
                v82 v82Var3 = chatAttachAlertPhotoLayout.N;
                if (v82Var3 != null) {
                    v82Var3.setVisibility(8);
                }
                g92 g92Var5 = chatAttachAlertPhotoLayout.h0;
                if (g92Var5 != null) {
                    g92Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
