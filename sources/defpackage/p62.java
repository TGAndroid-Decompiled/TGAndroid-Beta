package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p62 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public p62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                b72 b72Var = chatAttachAlertPhotoLayout.h0;
                if (b72Var != null && b72Var.isFrontface()) {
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
                b72 b72Var2 = chatAttachAlertPhotoLayout.h0;
                if (b72Var2 != null) {
                    b72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.B0();
                }
                b72 b72Var3 = chatAttachAlertPhotoLayout.h0;
                if (b72Var3 != null) {
                    b72Var3.setSystemUiVisibility(1028);
                }
                q62 q62Var = chatAttachAlertPhotoLayout.T;
                if (q62Var != null) {
                    q62Var.invalidate();
                    return;
                }
                return;
            default:
                k1g k1gVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                q62 q62Var2 = chatAttachAlertPhotoLayout.T;
                if (q62Var2 != null) {
                    q62Var2.invalidate();
                }
                b72 b72Var4 = chatAttachAlertPhotoLayout.h0;
                if (b72Var4 != null) {
                    b72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                ie ieVar = chatAttachAlertPhotoLayout.y0;
                if (ieVar != null) {
                    ieVar.setVisibility(8);
                }
                if (k1gVar != null) {
                    k1gVar.setVisibility(8);
                    k1gVar.setTag(null);
                }
                q62 q62Var3 = chatAttachAlertPhotoLayout.N;
                if (q62Var3 != null) {
                    q62Var3.setVisibility(8);
                }
                b72 b72Var5 = chatAttachAlertPhotoLayout.h0;
                if (b72Var5 != null) {
                    b72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
