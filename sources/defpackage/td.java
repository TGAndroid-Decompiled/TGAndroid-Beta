package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class td extends AnimatorListenerAdapter {
    public final byte a;
    public final wd b;

    public td(wd wdVar, byte b) {
        this.a = b;
        this.b = wdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wd wdVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = wdVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(wdVar);
                    return;
                }
                return;
            default:
                wdVar.t().removeView(wdVar.n1);
                DialogInterface.OnDismissListener onDismissListener = wdVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(wdVar);
                    return;
                }
                return;
        }
    }
}
