package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ewc extends AnimatorListenerAdapter {
    public final byte a;
    public final fwc b;

    public ewc(fwc fwcVar, byte b) {
        this.a = b;
        this.b = fwcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fwc fwcVar = this.b;
        switch (b) {
            case 0:
                fwcVar.b.setVisibility(8);
                return;
            default:
                fwcVar.c.setVisibility(8);
                return;
        }
    }
}
