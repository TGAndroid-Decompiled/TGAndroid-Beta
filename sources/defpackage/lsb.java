package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lsb extends AnimatorListenerAdapter {
    public final ftb a;

    public lsb(ftb ftbVar) {
        this.a = ftbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        ftb ftbVar = this.a;
        ayc[] aycVarArr = ftbVar.L0;
        if (ftbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        aycVarArr[c].setVisibility(4);
    }
}
