package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m52 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public m52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                x52 x52Var = chatAttachAlertPhotoLayout.Q;
                if (x52Var != null && x52Var.isFrontface()) {
                    i = 2131230932;
                } else {
                    i = 2131230933;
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
                x52 x52Var2 = chatAttachAlertPhotoLayout.Q;
                if (x52Var2 != null) {
                    x52Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.Q.invalidate();
                }
                if (chatAttachAlertPhotoLayout.c0) {
                    chatAttachAlertPhotoLayout.b.W3.m0();
                }
                x52 x52Var3 = chatAttachAlertPhotoLayout.Q;
                if (x52Var3 != null) {
                    x52Var3.setSystemUiVisibility(1028);
                }
                n52 n52Var = chatAttachAlertPhotoLayout.F;
                if (n52Var != null) {
                    n52Var.invalidate();
                    return;
                }
                return;
            default:
                g8d g8dVar = chatAttachAlertPhotoLayout.m0;
                chatAttachAlertPhotoLayout.k1.e();
                chatAttachAlertPhotoLayout.p1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.e0 = false;
                n52 n52Var2 = chatAttachAlertPhotoLayout.F;
                if (n52Var2 != null) {
                    n52Var2.invalidate();
                }
                x52 x52Var4 = chatAttachAlertPhotoLayout.Q;
                if (x52Var4 != null) {
                    x52Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.Q.invalidate();
                }
                chatAttachAlertPhotoLayout.c0 = false;
                zc zcVar = chatAttachAlertPhotoLayout.k0;
                if (zcVar != null) {
                    zcVar.setVisibility(8);
                }
                if (g8dVar != null) {
                    g8dVar.setVisibility(8);
                    g8dVar.setTag(null);
                }
                n52 n52Var3 = chatAttachAlertPhotoLayout.r;
                if (n52Var3 != null) {
                    n52Var3.setVisibility(8);
                }
                x52 x52Var5 = chatAttachAlertPhotoLayout.Q;
                if (x52Var5 != null) {
                    x52Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.Q.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
