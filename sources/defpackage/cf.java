package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class cf extends AnimatorListenerAdapter {
    public final byte a;
    public final ff b;

    public cf(ff ffVar, byte b) {
        this.a = b;
        this.b = ffVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ff ffVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = ffVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(ffVar);
                    return;
                }
                return;
            default:
                ffVar.u().removeView(ffVar.q1);
                DialogInterface.OnDismissListener onDismissListener = ffVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ffVar);
                    return;
                }
                return;
        }
    }
}
