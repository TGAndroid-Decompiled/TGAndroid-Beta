package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class sd extends AnimatorListenerAdapter {
    public final byte a;
    public final vd b;

    public sd(vd vdVar, byte b) {
        this.a = b;
        this.b = vdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vd vdVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = vdVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(vdVar);
                    return;
                }
                return;
            default:
                vdVar.t().removeView(vdVar.n1);
                DialogInterface.OnDismissListener onDismissListener = vdVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(vdVar);
                    return;
                }
                return;
        }
    }
}
