package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lrc extends AnimatorListenerAdapter {
    public final byte a;
    public final mrc b;

    public lrc(mrc mrcVar, byte b) {
        this.a = b;
        this.b = mrcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mrc mrcVar = this.b;
        switch (b) {
            case 0:
                mrcVar.b.setVisibility(8);
                return;
            default:
                mrcVar.c.setVisibility(8);
                return;
        }
    }
}
