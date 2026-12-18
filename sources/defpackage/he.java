package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class he extends AnimatorListenerAdapter {
    public final byte a;
    public final ke b;

    public he(ke keVar, byte b) {
        this.a = b;
        this.b = keVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ke keVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = keVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(keVar);
                    return;
                }
                return;
            default:
                keVar.u().removeView(keVar.q1);
                DialogInterface.OnDismissListener onDismissListener = keVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(keVar);
                    return;
                }
                return;
        }
    }
}
