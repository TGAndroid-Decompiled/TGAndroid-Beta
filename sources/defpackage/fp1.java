package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class fp1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final de0 c;
    public final bv1 d;
    public final qoa e;
    public final boolean f;
    public final qu1 h;
    public final cv1 n;

    public fp1(cv1 cv1Var, boolean z, boolean z2, de0 de0Var, bv1 bv1Var, qoa qoaVar, boolean z3, qu1 qu1Var) {
        this.n = cv1Var;
        this.a = z;
        this.b = z2;
        this.c = de0Var;
        this.d = bv1Var;
        this.e = qoaVar;
        this.f = z3;
        this.h = qu1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        cv1 cv1Var = this.n;
        cv1Var.W2[1] = null;
        cv1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.W2;
        if (animator.equals(objArr[1])) {
            de0 de0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && de0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(t43.h);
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
            if (de0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(de0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new lb1(this, (byte) 5));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
