package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class r62 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                c72 c72Var = chatAttachAlertPhotoLayout.e0;
                if (c72Var != null && c72Var.isFrontface()) {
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
                c72 c72Var2 = chatAttachAlertPhotoLayout.e0;
                if (c72Var2 != null) {
                    c72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.b0();
                }
                c72 c72Var3 = chatAttachAlertPhotoLayout.e0;
                if (c72Var3 != null) {
                    c72Var3.setSystemUiVisibility(1028);
                }
                s62 s62Var = chatAttachAlertPhotoLayout.Q;
                if (s62Var != null) {
                    s62Var.invalidate();
                    return;
                }
                return;
            default:
                jad jadVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.B1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                s62 s62Var2 = chatAttachAlertPhotoLayout.Q;
                if (s62Var2 != null) {
                    s62Var2.invalidate();
                }
                c72 c72Var4 = chatAttachAlertPhotoLayout.e0;
                if (c72Var4 != null) {
                    c72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                gd gdVar = chatAttachAlertPhotoLayout.v0;
                if (gdVar != null) {
                    gdVar.setVisibility(8);
                }
                if (jadVar != null) {
                    jadVar.setVisibility(8);
                    jadVar.setTag(null);
                }
                s62 s62Var3 = chatAttachAlertPhotoLayout.K;
                if (s62Var3 != null) {
                    s62Var3.setVisibility(8);
                }
                c72 c72Var5 = chatAttachAlertPhotoLayout.e0;
                if (c72Var5 != null) {
                    c72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
