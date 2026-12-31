package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class ef extends AnimatorListenerAdapter {
    public final byte a;
    public final hf b;

    public ef(hf hfVar, byte b) {
        this.a = b;
        this.b = hfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hf hfVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = hfVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(hfVar);
                    return;
                }
                return;
            default:
                hfVar.u().removeView(hfVar.q1);
                DialogInterface.OnDismissListener onDismissListener = hfVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(hfVar);
                    return;
                }
                return;
        }
    }
}
