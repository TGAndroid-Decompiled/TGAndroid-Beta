package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class ir1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final xf0 c;
    public final yw1 d;
    public final t3b e;
    public final boolean f;
    public final nw1 h;
    public final zw1 n;

    public ir1(zw1 zw1Var, boolean z, boolean z2, xf0 xf0Var, yw1 yw1Var, t3b t3bVar, boolean z3, nw1 nw1Var) {
        this.n = zw1Var;
        this.a = z;
        this.b = z2;
        this.c = xf0Var;
        this.d = yw1Var;
        this.e = t3bVar;
        this.f = z3;
        this.h = nw1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        zw1 zw1Var = this.n;
        zw1Var.Z2[1] = null;
        zw1Var.T2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.Z2;
        if (animator.equals(objArr[1])) {
            xf0 xf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && xf0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(i83.h);
            objArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, View.TRANSLATION_Y, 0.0f));
            }
            if (xf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(xf0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new fa1(this, (byte) 7));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
