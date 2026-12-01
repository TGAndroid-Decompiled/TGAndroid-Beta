package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jrc extends AnimatorListenerAdapter {
    public final byte a;
    public final krc b;

    public jrc(krc krcVar, byte b) {
        this.a = b;
        this.b = krcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        krc krcVar = this.b;
        switch (b) {
            case 0:
                krcVar.b.setVisibility(8);
                return;
            default:
                krcVar.c.setVisibility(8);
                return;
        }
    }
}
