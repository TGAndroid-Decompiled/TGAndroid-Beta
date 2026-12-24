package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class ge extends AnimatorListenerAdapter {
    public final byte a;
    public final je b;

    public ge(je jeVar, byte b) {
        this.a = b;
        this.b = jeVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        je jeVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = jeVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(jeVar);
                    return;
                }
                return;
            default:
                jeVar.u().removeView(jeVar.n1);
                DialogInterface.OnDismissListener onDismissListener = jeVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(jeVar);
                    return;
                }
                return;
        }
    }
}
