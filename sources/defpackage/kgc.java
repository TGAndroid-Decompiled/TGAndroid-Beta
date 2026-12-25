package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kgc extends AnimatorListenerAdapter {
    public final byte a;
    public final lgc b;

    public kgc(lgc lgcVar, byte b) {
        this.a = b;
        this.b = lgcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lgc lgcVar = this.b;
        switch (b) {
            case 0:
                lgcVar.b.s.setVisibility(8);
                return;
            default:
                lgcVar.b.a.setVisibility(8);
                return;
        }
    }
}
