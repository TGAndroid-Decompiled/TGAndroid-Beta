package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dkf extends AnimatorListenerAdapter {
    public final byte a;
    public final fkf b;

    public dkf(fkf fkfVar, byte b) {
        this.a = b;
        this.b = fkfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fkf fkfVar = this.b;
        switch (b) {
            case 0:
                fkfVar.r = 0;
                fkfVar.invalidate();
                return;
            default:
                fkfVar.s = 0;
                fkfVar.invalidate();
                return;
        }
    }
}
