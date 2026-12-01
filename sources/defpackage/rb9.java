package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rb9 extends AnimatorListenerAdapter {
    public final int a;
    public final int[] b;
    public final jp c;

    public rb9(jp jpVar, int i, int[] iArr) {
        this.c = jpVar;
        this.a = i;
        this.b = iArr;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jp jpVar = this.c;
        ((qb9) jpVar.d).scrollBy(0, this.a - this.b[0]);
        jpVar.c = null;
    }
}
