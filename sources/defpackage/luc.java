package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class luc extends AnimatorListenerAdapter {
    public final byte a;
    public final muc b;

    public luc(muc mucVar, byte b) {
        this.a = b;
        this.b = mucVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        muc mucVar = this.b;
        switch (b) {
            case 0:
                mucVar.b.setVisibility(8);
                return;
            default:
                mucVar.c.setVisibility(8);
                return;
        }
    }
}
