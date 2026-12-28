package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class qq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final cg0 c;
    public final xv1 d;
    public final hua e;
    public final boolean f;
    public final ov1 h;
    public final yv1 n;

    public qq1(yv1 yv1Var, boolean z, boolean z2, cg0 cg0Var, xv1 xv1Var, hua huaVar, boolean z3, ov1 ov1Var) {
        this.n = yv1Var;
        this.a = z;
        this.b = z2;
        this.c = cg0Var;
        this.d = xv1Var;
        this.e = huaVar;
        this.f = z3;
        this.h = ov1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        yv1 yv1Var = this.n;
        yv1Var.a3[1] = null;
        yv1Var.U2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.a3;
        if (animator.equals(objArr[1])) {
            cg0 cg0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && cg0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(h63.h);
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
            if (cg0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(cg0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new sz0(this, (byte) 8));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
