package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class pq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final lf0 c;
    public final jw1 d;
    public final qua e;
    public final boolean f;
    public final yv1 h;
    public final kw1 n;

    public pq1(kw1 kw1Var, boolean z, boolean z2, lf0 lf0Var, jw1 jw1Var, qua quaVar, boolean z3, yv1 yv1Var) {
        this.n = kw1Var;
        this.a = z;
        this.b = z2;
        this.c = lf0Var;
        this.d = jw1Var;
        this.e = quaVar;
        this.f = z3;
        this.h = yv1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        kw1 kw1Var = this.n;
        kw1Var.W2[1] = null;
        kw1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.W2;
        if (animator.equals(objArr[1])) {
            lf0 lf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && lf0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(t63.h);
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
            if (lf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(lf0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new l91(this, (byte) 7));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
