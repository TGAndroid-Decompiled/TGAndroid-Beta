package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e62 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public e62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                p62 p62Var = chatAttachAlertPhotoLayout.e0;
                if (p62Var != null && p62Var.isFrontface()) {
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
                p62 p62Var2 = chatAttachAlertPhotoLayout.e0;
                if (p62Var2 != null) {
                    p62Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.b0();
                }
                p62 p62Var3 = chatAttachAlertPhotoLayout.e0;
                if (p62Var3 != null) {
                    p62Var3.setSystemUiVisibility(1028);
                }
                f62 f62Var = chatAttachAlertPhotoLayout.Q;
                if (f62Var != null) {
                    f62Var.invalidate();
                    return;
                }
                return;
            default:
                k9d k9dVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.B1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                f62 f62Var2 = chatAttachAlertPhotoLayout.Q;
                if (f62Var2 != null) {
                    f62Var2.invalidate();
                }
                p62 p62Var4 = chatAttachAlertPhotoLayout.e0;
                if (p62Var4 != null) {
                    p62Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                yc ycVar = chatAttachAlertPhotoLayout.v0;
                if (ycVar != null) {
                    ycVar.setVisibility(8);
                }
                if (k9dVar != null) {
                    k9dVar.setVisibility(8);
                    k9dVar.setTag(null);
                }
                f62 f62Var3 = chatAttachAlertPhotoLayout.K;
                if (f62Var3 != null) {
                    f62Var3.setVisibility(8);
                }
                p62 p62Var5 = chatAttachAlertPhotoLayout.e0;
                if (p62Var5 != null) {
                    p62Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
