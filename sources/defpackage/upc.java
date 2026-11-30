package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class upc extends AnimatorListenerAdapter {
    public final byte a;
    public final wpc b;

    public upc(wpc wpcVar, byte b) {
        this.a = b;
        this.b = wpcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wpc wpcVar = this.b;
        switch (b) {
            case 0:
                wpcVar.r = 0;
                wpcVar.invalidate();
                return;
            default:
                wpcVar.s = 0;
                wpcVar.invalidate();
                return;
        }
    }
}
