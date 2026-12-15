package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mwc extends AnimatorListenerAdapter {
    public final byte a;
    public final nwc b;

    public mwc(nwc nwcVar, byte b) {
        this.a = b;
        this.b = nwcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nwc nwcVar = this.b;
        switch (b) {
            case 0:
                nwcVar.b.setVisibility(8);
                return;
            default:
                nwcVar.c.setVisibility(8);
                return;
        }
    }
}
