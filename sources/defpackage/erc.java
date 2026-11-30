package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class erc extends AnimatorListenerAdapter {
    public final byte a;
    public final grc b;

    public erc(grc grcVar, byte b) {
        this.a = b;
        this.b = grcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        grc grcVar = this.b;
        switch (b) {
            case 0:
                grcVar.r = 0;
                grcVar.invalidate();
                return;
            default:
                grcVar.s = 0;
                grcVar.invalidate();
                return;
        }
    }
}
