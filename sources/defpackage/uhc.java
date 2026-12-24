package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uhc extends AnimatorListenerAdapter {
    public final byte a;
    public final vhc b;

    public uhc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.b.s.setVisibility(8);
                return;
            default:
                vhcVar.b.a.setVisibility(8);
                return;
        }
    }
}
