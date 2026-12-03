package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mc9 extends AnimatorListenerAdapter {
    public final int a;
    public final int[] b;
    public final wp c;

    public mc9(wp wpVar, int i, int[] iArr) {
        this.c = wpVar;
        this.a = i;
        this.b = iArr;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wp wpVar = this.c;
        ((lc9) wpVar.d).scrollBy(0, this.a - this.b[0]);
        wpVar.c = null;
    }
}
