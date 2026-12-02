package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class eq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final af0 c;
    public final aw1 d;
    public final ura e;
    public final boolean f;
    public final pv1 h;
    public final bw1 n;

    public eq1(bw1 bw1Var, boolean z, boolean z2, af0 af0Var, aw1 aw1Var, ura uraVar, boolean z3, pv1 pv1Var) {
        this.n = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = af0Var;
        this.d = aw1Var;
        this.e = uraVar;
        this.f = z3;
        this.h = pv1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        bw1 bw1Var = this.n;
        bw1Var.W2[1] = null;
        bw1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.W2;
        if (animator.equals(objArr[1])) {
            af0 af0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && af0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(j63.h);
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
            if (af0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(af0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new z81(this, (byte) 7));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
