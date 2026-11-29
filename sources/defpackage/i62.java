package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class i62 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public i62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                ImageView imageView = chatAttachAlertPhotoLayout.s0;
                t62 t62Var = chatAttachAlertPhotoLayout.Q;
                if (t62Var != null && t62Var.isFrontface()) {
                    i = 2131230930;
                } else {
                    i = 2131230931;
                }
                imageView.setImageResource(i);
                ObjectAnimator.ofFloat(imageView, View.SCALE_X, 1.0f).setDuration(100L).start();
                return;
            case 1:
                chatAttachAlertPhotoLayout.n0 = null;
                return;
            case 2:
                chatAttachAlertPhotoLayout.k1.e();
                chatAttachAlertPhotoLayout.e0 = false;
                t62 t62Var2 = chatAttachAlertPhotoLayout.Q;
                if (t62Var2 != null) {
                    t62Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.Q.invalidate();
                }
                if (chatAttachAlertPhotoLayout.c0) {
                    chatAttachAlertPhotoLayout.b.W3.m0();
                }
                t62 t62Var3 = chatAttachAlertPhotoLayout.Q;
                if (t62Var3 != null) {
                    t62Var3.setSystemUiVisibility(1028);
                }
                j62 j62Var = chatAttachAlertPhotoLayout.F;
                if (j62Var != null) {
                    j62Var.invalidate();
                    return;
                }
                return;
            default:
                a7d a7dVar = chatAttachAlertPhotoLayout.m0;
                chatAttachAlertPhotoLayout.k1.e();
                chatAttachAlertPhotoLayout.p1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.e0 = false;
                j62 j62Var2 = chatAttachAlertPhotoLayout.F;
                if (j62Var2 != null) {
                    j62Var2.invalidate();
                }
                t62 t62Var4 = chatAttachAlertPhotoLayout.Q;
                if (t62Var4 != null) {
                    t62Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.Q.invalidate();
                }
                chatAttachAlertPhotoLayout.c0 = false;
                zd zdVar = chatAttachAlertPhotoLayout.k0;
                if (zdVar != null) {
                    zdVar.setVisibility(8);
                }
                if (a7dVar != null) {
                    a7dVar.setVisibility(8);
                    a7dVar.setTag(null);
                }
                j62 j62Var3 = chatAttachAlertPhotoLayout.r;
                if (j62Var3 != null) {
                    j62Var3.setVisibility(8);
                }
                t62 t62Var5 = chatAttachAlertPhotoLayout.Q;
                if (t62Var5 != null) {
                    t62Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.Q.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
