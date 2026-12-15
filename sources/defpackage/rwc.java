package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rwc extends AnimatorListenerAdapter {
    public final byte a;
    public final swc b;

    public rwc(swc swcVar, byte b) {
        this.a = b;
        this.b = swcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        swc swcVar = this.b;
        switch (b) {
            case 0:
                swcVar.b.setVisibility(8);
                return;
            default:
                swcVar.c.setVisibility(8);
                return;
        }
    }
}
