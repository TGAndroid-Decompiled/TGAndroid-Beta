package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p82 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public p82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                b92 b92Var = chatAttachAlertPhotoLayout.h0;
                if (b92Var != null && b92Var.isFrontface()) {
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
                b92 b92Var2 = chatAttachAlertPhotoLayout.h0;
                if (b92Var2 != null) {
                    b92Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.m0();
                }
                b92 b92Var3 = chatAttachAlertPhotoLayout.h0;
                if (b92Var3 != null) {
                    b92Var3.setSystemUiVisibility(1028);
                }
                q82 q82Var = chatAttachAlertPhotoLayout.T;
                if (q82Var != null) {
                    q82Var.invalidate();
                    return;
                }
                return;
            default:
                abf abfVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                q82 q82Var2 = chatAttachAlertPhotoLayout.T;
                if (q82Var2 != null) {
                    q82Var2.invalidate();
                }
                b92 b92Var4 = chatAttachAlertPhotoLayout.h0;
                if (b92Var4 != null) {
                    b92Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                me meVar = chatAttachAlertPhotoLayout.y0;
                if (meVar != null) {
                    meVar.setVisibility(8);
                }
                if (abfVar != null) {
                    abfVar.setVisibility(8);
                    abfVar.setTag(null);
                }
                q82 q82Var3 = chatAttachAlertPhotoLayout.N;
                if (q82Var3 != null) {
                    q82Var3.setVisibility(8);
                }
                b92 b92Var5 = chatAttachAlertPhotoLayout.h0;
                if (b92Var5 != null) {
                    b92Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
