package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class fe extends AnimatorListenerAdapter {
    public final byte a;
    public final ie b;

    public fe(ie ieVar, byte b) {
        this.a = b;
        this.b = ieVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ie ieVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = ieVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(ieVar);
                    return;
                }
                return;
            default:
                ieVar.u().removeView(ieVar.n1);
                DialogInterface.OnDismissListener onDismissListener = ieVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ieVar);
                    return;
                }
                return;
        }
    }
}
