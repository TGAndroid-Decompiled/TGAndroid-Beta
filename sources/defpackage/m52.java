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
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                x52 x52Var = chatAttachAlertPhotoLayout.h0;
                if (x52Var != null && x52Var.isFrontface()) {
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
                x52 x52Var2 = chatAttachAlertPhotoLayout.h0;
                if (x52Var2 != null) {
                    x52Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.A0();
                }
                x52 x52Var3 = chatAttachAlertPhotoLayout.h0;
                if (x52Var3 != null) {
                    x52Var3.setSystemUiVisibility(1028);
                }
                n52 n52Var = chatAttachAlertPhotoLayout.T;
                if (n52Var != null) {
                    n52Var.invalidate();
                    return;
                }
                return;
            default:
                ucg ucgVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                n52 n52Var2 = chatAttachAlertPhotoLayout.T;
                if (n52Var2 != null) {
                    n52Var2.invalidate();
                }
                x52 x52Var4 = chatAttachAlertPhotoLayout.h0;
                if (x52Var4 != null) {
                    x52Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                ke keVar = chatAttachAlertPhotoLayout.y0;
                if (keVar != null) {
                    keVar.setVisibility(8);
                }
                if (ucgVar != null) {
                    ucgVar.setVisibility(8);
                    ucgVar.setTag(null);
                }
                n52 n52Var3 = chatAttachAlertPhotoLayout.N;
                if (n52Var3 != null) {
                    n52Var3.setVisibility(8);
                }
                x52 x52Var5 = chatAttachAlertPhotoLayout.h0;
                if (x52Var5 != null) {
                    x52Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
