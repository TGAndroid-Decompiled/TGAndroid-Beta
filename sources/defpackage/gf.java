package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class gf extends AnimatorListenerAdapter {
    public final byte a;
    public final kf b;

    public gf(kf kfVar, byte b) {
        this.a = b;
        this.b = kfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kf kfVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = kfVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(kfVar);
                    return;
                }
                return;
            default:
                kfVar.u().removeView(kfVar.q1);
                DialogInterface.OnDismissListener onDismissListener = kfVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(kfVar);
                    return;
                }
                return;
        }
    }
}
