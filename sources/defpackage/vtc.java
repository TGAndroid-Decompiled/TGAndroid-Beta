package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vtc extends AnimatorListenerAdapter {
    public final byte a;
    public final wtc b;

    public vtc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                wtcVar.b.setVisibility(8);
                return;
            default:
                wtcVar.c.setVisibility(8);
                return;
        }
    }
}
