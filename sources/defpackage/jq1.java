package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class jq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final mf0 c;
    public final yv1 d;
    public final xxa e;
    public final boolean f;
    public final nv1 h;
    public final zv1 n;

    public jq1(zv1 zv1Var, boolean z, boolean z2, mf0 mf0Var, yv1 yv1Var, xxa xxaVar, boolean z3, nv1 nv1Var) {
        this.n = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = mf0Var;
        this.d = yv1Var;
        this.e = xxaVar;
        this.f = z3;
        this.h = nv1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        zv1 zv1Var = this.n;
        zv1Var.X2[1] = null;
        zv1Var.R2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.X2;
        if (animator.equals(objArr[1])) {
            mf0 mf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && mf0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(a73.h);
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
            if (mf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(mf0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new l91(this, (byte) 7));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
