package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uuc extends AnimatorListenerAdapter {
    public final byte a;
    public final vuc b;

    public uuc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.b.setVisibility(8);
                return;
            default:
                vucVar.c.setVisibility(8);
                return;
        }
    }
}
