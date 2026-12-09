package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class a72 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public a72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                l72 l72Var = chatAttachAlertPhotoLayout.e0;
                if (l72Var != null && l72Var.isFrontface()) {
                    i = 2131230932;
                } else {
                    i = 2131230933;
                }
                imageView.setImageResource(i);
                ObjectAnimator.ofFloat(imageView, View.SCALE_X, 1.0f).setDuration(100L).start();
                return;
            case 1:
                chatAttachAlertPhotoLayout.y0 = null;
                return;
            case 2:
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.p0 = false;
                l72 l72Var2 = chatAttachAlertPhotoLayout.e0;
                if (l72Var2 != null) {
                    l72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.I();
                }
                l72 l72Var3 = chatAttachAlertPhotoLayout.e0;
                if (l72Var3 != null) {
                    l72Var3.setSystemUiVisibility(1028);
                }
                b72 b72Var = chatAttachAlertPhotoLayout.Q;
                if (b72Var != null) {
                    b72Var.invalidate();
                    return;
                }
                return;
            default:
                wcd wcdVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.B1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                b72 b72Var2 = chatAttachAlertPhotoLayout.Q;
                if (b72Var2 != null) {
                    b72Var2.invalidate();
                }
                l72 l72Var4 = chatAttachAlertPhotoLayout.e0;
                if (l72Var4 != null) {
                    l72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                kd kdVar = chatAttachAlertPhotoLayout.v0;
                if (kdVar != null) {
                    kdVar.setVisibility(8);
                }
                if (wcdVar != null) {
                    wcdVar.setVisibility(8);
                    wcdVar.setTag(null);
                }
                b72 b72Var3 = chatAttachAlertPhotoLayout.K;
                if (b72Var3 != null) {
                    b72Var3.setVisibility(8);
                }
                l72 l72Var5 = chatAttachAlertPhotoLayout.e0;
                if (l72Var5 != null) {
                    l72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
