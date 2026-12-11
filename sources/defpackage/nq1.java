package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class nq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final lf0 c;
    public final gw1 d;
    public final kua e;
    public final boolean f;
    public final vv1 h;
    public final hw1 n;

    public nq1(hw1 hw1Var, boolean z, boolean z2, lf0 lf0Var, gw1 gw1Var, kua kuaVar, boolean z3, vv1 vv1Var) {
        this.n = hw1Var;
        this.a = z;
        this.b = z2;
        this.c = lf0Var;
        this.d = gw1Var;
        this.e = kuaVar;
        this.f = z3;
        this.h = vv1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        hw1 hw1Var = this.n;
        hw1Var.W2[1] = null;
        hw1Var.Q2[1].setTranslationY(0.0f);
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
            objArr[1].setInterpolator(r63.h);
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
