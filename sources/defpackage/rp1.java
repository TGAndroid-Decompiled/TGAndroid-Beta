package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class rp1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final ne0 c;
    public final nv1 d;
    public final ara e;
    public final boolean f;
    public final cv1 h;
    public final ov1 n;

    public rp1(ov1 ov1Var, boolean z, boolean z2, ne0 ne0Var, nv1 nv1Var, ara araVar, boolean z3, cv1 cv1Var) {
        this.n = ov1Var;
        this.a = z;
        this.b = z2;
        this.c = ne0Var;
        this.d = nv1Var;
        this.e = araVar;
        this.f = z3;
        this.h = cv1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        ov1 ov1Var = this.n;
        ov1Var.W2[1] = null;
        ov1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.W2;
        if (animator.equals(objArr[1])) {
            ne0 ne0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && ne0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(q53.h);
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
            if (ne0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(ne0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new n81(this, (byte) 7));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
