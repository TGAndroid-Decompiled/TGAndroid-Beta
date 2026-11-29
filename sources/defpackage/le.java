package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class le extends AnimatorListenerAdapter {
    public final byte a;
    public final oe b;

    public le(oe oeVar, byte b) {
        this.a = b;
        this.b = oeVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oe oeVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = oeVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(oeVar);
                    return;
                }
                return;
            default:
                oeVar.t().removeView(oeVar.n1);
                DialogInterface.OnDismissListener onDismissListener = oeVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(oeVar);
                    return;
                }
                return;
        }
    }
}
