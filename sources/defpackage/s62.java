package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s62 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public s62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                d72 d72Var = chatAttachAlertPhotoLayout.e0;
                if (d72Var != null && d72Var.isFrontface()) {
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
                d72 d72Var2 = chatAttachAlertPhotoLayout.e0;
                if (d72Var2 != null) {
                    d72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.b0();
                }
                d72 d72Var3 = chatAttachAlertPhotoLayout.e0;
                if (d72Var3 != null) {
                    d72Var3.setSystemUiVisibility(1028);
                }
                t62 t62Var = chatAttachAlertPhotoLayout.Q;
                if (t62Var != null) {
                    t62Var.invalidate();
                    return;
                }
                return;
            default:
                iad iadVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.B1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                t62 t62Var2 = chatAttachAlertPhotoLayout.Q;
                if (t62Var2 != null) {
                    t62Var2.invalidate();
                }
                d72 d72Var4 = chatAttachAlertPhotoLayout.e0;
                if (d72Var4 != null) {
                    d72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                hd hdVar = chatAttachAlertPhotoLayout.v0;
                if (hdVar != null) {
                    hdVar.setVisibility(8);
                }
                if (iadVar != null) {
                    iadVar.setVisibility(8);
                    iadVar.setTag(null);
                }
                t62 t62Var3 = chatAttachAlertPhotoLayout.K;
                if (t62Var3 != null) {
                    t62Var3.setVisibility(8);
                }
                d72 d72Var5 = chatAttachAlertPhotoLayout.e0;
                if (d72Var5 != null) {
                    d72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
