package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class hf extends AnimatorListenerAdapter {
    public final byte a;
    public final lf b;

    public hf(lf lfVar, byte b) {
        this.a = b;
        this.b = lfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lf lfVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = lfVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(lfVar);
                    return;
                }
                return;
            default:
                lfVar.u().removeView(lfVar.q1);
                DialogInterface.OnDismissListener onDismissListener = lfVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(lfVar);
                    return;
                }
                return;
        }
    }
}
