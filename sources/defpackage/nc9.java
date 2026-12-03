package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nc9 extends AnimatorListenerAdapter {
    public final int a;
    public final int[] b;
    public final xp c;

    public nc9(xp xpVar, int i, int[] iArr) {
        this.c = xpVar;
        this.a = i;
        this.b = iArr;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xp xpVar = this.c;
        ((mc9) xpVar.d).scrollBy(0, this.a - this.b[0]);
        xpVar.c = null;
    }
}
